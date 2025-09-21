package com.example.demo.bootstrap;

import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;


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
    public void run(String... args) throws Exception {

        System.out.println("Started in Bootstrap");

        long partCount = partRepository.count();
        long productCount = productRepository.count();

        // Seed ONLY when both parts and products are empty (per requirement E)
        if (partCount == 0 && productCount == 0) {

            // ----- Create 5 parts with min/max (G3) -----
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

            partRepository.saveAll(Arrays.asList(cpuCooler, ram, psu, mobo, ssd));

            // ----- Create 5 products (E) -----
            Product p1 = new Product("CPU full", 200.99, 10);
            Product p2 = new Product("Gaming CPU", 250.99, 5);
            Product p3 = new Product("Mini Laptop", 100.99, 5);
            Product p4 = new Product("Mini CPU", 229.99, 2);
            Product p5 = new Product("Ipad large", 499.99, 1);

            // Associate parts to products using a Set (no duplicate parts in a product)
            p1.setParts(new HashSet<>(Arrays.asList(cpuCooler, ram, mobo, psu, ssd)));
            p2.setParts(new HashSet<>(Arrays.asList(cpuCooler, ram, mobo, psu)));
            p3.setParts(new HashSet<>(Arrays.asList(ram, ssd, mobo, psu)));
            p4.setParts(new HashSet<>(Arrays.asList(cpuCooler, psu, ssd)));
            p5.setParts(new HashSet<>(Arrays.asList(ram, ssd)));

            productRepository.saveAll(Arrays.asList(p1, p2, p3, p4, p5));

            System.out.println("Seeded 5 parts and 5 products (with min/max).");
        } else {
            System.out.println("Skipping seed: inventory already present.");
        }

        System.out.println("Number of Products " + productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts " + partRepository.count());
        System.out.println(partRepository.findAll());
    }

}
