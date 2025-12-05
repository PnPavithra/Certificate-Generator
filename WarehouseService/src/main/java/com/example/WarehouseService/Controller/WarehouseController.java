package com.example.WarehouseService.Controller;

import com.example.WarehouseService.Model.ProductStock;
import com.example.WarehouseService.Model.Warehouse;
import com.example.WarehouseService.Repository.ProductStockRepository;
import com.example.WarehouseService.Repository.WarehouseRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/warehouse")
public class WarehouseController {

    private final WarehouseRepository warehouseRepo;
    private final ProductStockRepository stockRepo;

    public WarehouseController(WarehouseRepository warehouseRepo, ProductStockRepository stockRepo) {
        this.warehouseRepo = warehouseRepo;
        this.stockRepo = stockRepo;
    }

    // ---------------------------
    // WAREHOUSE CRUD
    // ---------------------------

    // CREATE warehouse
    @PostMapping("/add")
    public Warehouse addWarehouse(@RequestBody Warehouse warehouse) {
        return warehouseRepo.save(warehouse);
    }

    // READ - all warehouses
    @GetMapping("/all")
    public List<Warehouse> getAllWarehouses() {
        return warehouseRepo.findAll();
    }

    // READ - single warehouse by ID
    @GetMapping("/{id}")
    public Warehouse getWarehouseById(@PathVariable int id) {
        return warehouseRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Warehouse not found with id: " + id));
    }

    // UPDATE warehouse
    @PutMapping("/update/{id}")
    public Warehouse updateWarehouse(@PathVariable int id, @RequestBody Warehouse updated) {
        Warehouse existing = warehouseRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Warehouse not found with id: " + id));

        existing.setName(updated.getName());
        existing.setCity(updated.getCity());
        existing.setState(updated.getState());
        existing.setStatus(updated.getStatus());

        return warehouseRepo.save(existing);
    }

    // DELETE warehouse (also deletes its stock entries to avoid FK issues)
    @DeleteMapping("/{id}")
    public String deleteWarehouse(@PathVariable int id) {

        // Delete all stock entries for this warehouse first
        List<ProductStock> stocks = stockRepo.findByWarehouseId(id);
        stockRepo.deleteAll(stocks);

        warehouseRepo.deleteById(id);
        return "Warehouse deleted successfully!";
    }

    // ---------------------------
    // PRODUCT STOCK "CRUD-ish"
    // ---------------------------

    // CREATE or INCREMENT stock
    @PostMapping("/stock")
    public ProductStock addStock(@RequestBody ProductStock stock) {

        int warehouseId = stock.getWarehouse().getId();
        String productId = stock.getProductId();

        // Load actual warehouse
        Warehouse realWh = warehouseRepo.findById(warehouseId)
                .orElseThrow(() -> new RuntimeException("Warehouse not found with id: " + warehouseId));

        // Check if stock already exists
        ProductStock existing = stockRepo.findByWarehouseIdAndProductId(warehouseId, productId);

        if (existing != null) {
            // Update quantity (ADD)
            existing.setQuantity(existing.getQuantity() + stock.getQuantity());
            return stockRepo.save(existing);
        }

        // If new stock, assign warehouse and save
        stock.setWarehouse(realWh);
        return stockRepo.save(stock);
    }

    // READ - all stock entries
    @GetMapping("/stock")
    public List<ProductStock> getAllStock() {
        return stockRepo.findAll();
    }

    // READ - stock by warehouse
    @GetMapping("/stock/warehouse/{warehouseId}")
    public List<ProductStock> getStockByWarehouse(@PathVariable int warehouseId) {
        return stockRepo.findByWarehouseId(warehouseId);
    }

    // READ - stock by product across warehouses
    @GetMapping("/availability/{productId}")
    public List<ProductStock> checkAvailability(@PathVariable String productId) {
        return stockRepo.findByProductId(productId);
    }

    // UPDATE - generic update for stock (overwrite quantity, productId, warehouse)
    @PutMapping("/stock/{id}")
    public ProductStock updateStock(@PathVariable int id, @RequestBody ProductStock updated) {

        ProductStock existing = stockRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Stock entry not found with id: " + id));

        existing.setProductId(updated.getProductId());
        existing.setQuantity(updated.getQuantity());

        // Optionally update warehouse
        if (updated.getWarehouse() != null && updated.getWarehouse().getId() != 0) {
            Warehouse realWh = warehouseRepo.findById(updated.getWarehouse().getId())
                    .orElseThrow(() -> new RuntimeException("Warehouse not found with id: " +
                            updated.getWarehouse().getId()));
            existing.setWarehouse(realWh);
        }

        return stockRepo.save(existing);
    }

    // DELETE - stock by ID
    @DeleteMapping("/stock/{id}")
    public String deleteStock(@PathVariable int id) {
        stockRepo.deleteById(id);
        return "Stock entry deleted successfully!";
    }

    // SPECIAL UPDATE: Reduce stock (already existed)
    @PutMapping("/reduceStock")
    public String reduceStock(@RequestParam int warehouseId,
                              @RequestParam String productId,
                              @RequestParam int quantity) {

        // Fetch stock entry for that warehouse + product
        ProductStock stock = stockRepo.findByWarehouseIdAndProductId(warehouseId, productId);

        if (stock == null) {
            return "Product not found in this warehouse";
        }

        if (stock.getQuantity() < quantity) {
            return "Not enough stock available";
        }

        // Reduce stock
        stock.setQuantity(stock.getQuantity() - quantity);
        stockRepo.save(stock);

        return "Stock updated successfully!";
    }
}
