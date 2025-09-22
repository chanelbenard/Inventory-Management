package com.example.demo.bootstrap;

import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.HashMap;
import java.util.Set;
import java.util.function.BiConsumer;





import java.util.Arrays;
import java.util.HashSet;


@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;
    private final OutsourcedPartRepository outsourcedPartRepository;

    public BootStrapData(PartRepository partRepository,
                         ProductRepository productRepository,
                         OutsourcedPartRepository outsourcedPartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository = outsourcedPartRepository;
    }

    @Override
    public void run(String... args) {

        System.out.println("Started in Bootstrap");

        long partCount = partRepository.count();
        long productCount = productRepository.count();

        // 1) Seed PARTS if missing
        if (partRepository.count()==0)
            {

            OutsourcedPart cpuCooler = new OutsourcedPart();
            cpuCooler.setName("CPU Cooler");
            cpuCooler.setPrice(10.99);
            cpuCooler.setInv(2);
            cpuCooler.setCompanyName("GenericCo");
            cpuCooler.setMin(0);
            cpuCooler.setMax(20);

            OutsourcedPart ram = new OutsourcedPart();
            ram.setName("Ram");
            ram.setPrice(13.99);
            ram.setInv(2);
            ram.setCompanyName("MemX");
            ram.setMin(0);
            ram.setMax(50);

            OutsourcedPart psu = new OutsourcedPart();
            psu.setName("PSU");
            psu.setPrice(50.99);
            psu.setInv(12);
            psu.setCompanyName("PSUPro");
            psu.setMin(0);
            psu.setMax(50);

            OutsourcedPart mobo = new OutsourcedPart();
            mobo.setName("Motherboard");
            mobo.setPrice(52.99);
            mobo.setInv(8);
            mobo.setCompanyName("BoardWorks");
            mobo.setMin(0);
            mobo.setMax(50);

            OutsourcedPart ssd = new OutsourcedPart();
            ssd.setName("SSD");
            ssd.setPrice(5.99);
            ssd.setInv(1);
            ssd.setCompanyName("FlashCo");
            ssd.setMin(0);
            ssd.setMax(50);

            partRepository.save(cpuCooler);
            partRepository.save(ram);
            partRepository.save(psu);
            partRepository.save(mobo);
            partRepository.save(ssd);



//            partRepository.saveAll(Arrays.asList(cpuCooler, ram, psu, mobo, ssd));
//            System.out.println("Seeded 5 parts.");
        }

        // 2) Seed PRODUCTS if missing
        if (productCount == 0) {
            Product p1 = new Product("CPU full",   200.99, 10);
            Product p2 = new Product("Gaming CPU",  250.99, 5);
            Product p3 = new Product("Mini Laptop", 100.99, 5);
            Product p4 = new Product("Mini CPU",    229.99, 2);
            Product p5 = new Product("Ipad large",  499.99, 1);



            productRepository.save(p1);
            productRepository.save(p2);
            productRepository.save(p3);
            productRepository.save(p4);
            productRepository.save(p5);



            // Save first so they have IDs
//            productRepository.saveAll(Arrays.asList(p1, p2, p3, p4, p5));
//
//            // Load existing parts and index by name
//            Map<String, Part> byName = new HashMap<>();
//            for (Part pt : partRepository.findAll()) {
//                byName.put(pt.getName(), pt);
//            }
//
//            // Link helper: update BOTH sides; record touched owning-side Parts
//            Set<Part> touched = new HashSet<>();
//            BiConsumer<Product, Part[]> link = (prod, parts) -> {
//                for (Part pt : parts) {
//                    prod.getParts().add(pt);     // inverse side
//                    pt.getProducts().add(prod);  // owning side -> required for join table
//                    touched.add(pt);
//                }
//            };
//
//            link.accept(p1, new Part[]{ byName.get("CPU Cooler"), byName.get("Ram"),
//                    byName.get("Motherboard"), byName.get("PSU"), byName.get("SSD") });
//            link.accept(p2, new Part[]{ byName.get("CPU Cooler"), byName.get("Ram"),
//                    byName.get("Motherboard"), byName.get("PSU") });
//            link.accept(p3, new Part[]{ byName.get("Ram"), byName.get("SSD"),
//                    byName.get("Motherboard"), byName.get("PSU") });
//            link.accept(p4, new Part[]{ byName.get("CPU Cooler"), byName.get("PSU"),
//                    byName.get("SSD") });
//            link.accept(p5, new Part[]{ byName.get("Ram"), byName.get("SSD") });
//
//            // Persist the join rows by saving the OWNING side (Part)
//            partRepository.saveAll(touched);
//
//            System.out.println("Seeded 5 products and linked parts.");
        }

        System.out.println("Number of Products " + productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts " + partRepository.count());
        System.out.println(partRepository.findAll());
    }
}
