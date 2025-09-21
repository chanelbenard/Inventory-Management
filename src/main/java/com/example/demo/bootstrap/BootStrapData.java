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

        // print existing outsourced parts
        outsourcedPartRepository.findAll()
                .forEach(p -> System.out.println(p.getName() + " " + p.getCompanyName()));

        System.out.println("Started in Bootstrap");

        // = CONDITIONAL SEEDING ===
        // Seed ONLY when BOTH Parts AND Products are empty (prevents overwriting real data)
        if (partRepository.count() == 0 && productRepository.count() == 0) {
            System.out.println("Seeding sample inventory (Computer Store) ...");

            // ------- PARTS -----
            OutsourcedPart cpuCooler = new OutsourcedPart();
            cpuCooler.setName("CPU Cooler");
            cpuCooler.setPrice(10.99);
            cpuCooler.setInv(2);
            cpuCooler.setCompanyName("GenericCo");

            OutsourcedPart ram = new OutsourcedPart();
            ram.setName("Ram");
            ram.setPrice(13.99);
            ram.setInv(2);
            ram.setCompanyName("MemX");

            OutsourcedPart psu = new OutsourcedPart();
            psu.setName("PSU");
            psu.setPrice(50.99);
            psu.setInv(12);
            psu.setCompanyName("PSUPro");

            OutsourcedPart mobo = new OutsourcedPart();
            mobo.setName("Motherboard");
            mobo.setPrice(52.99);
            mobo.setInv(8);
            mobo.setCompanyName("BoardWorks");

            OutsourcedPart ssd = new OutsourcedPart();
            ssd.setName("SSD");
            ssd.setPrice(5.99);
            ssd.setInv(1);
            ssd.setCompanyName("FlashCo");

            partRepository.saveAll(Arrays.asList(cpuCooler, ram, psu, mobo, ssd));

            // ---- PRODUCTS  ------
            Product cpuFull = new Product();
            cpuFull.setName("CPU full");
            cpuFull.setPrice(200.99);
            cpuFull.setInv(10);
            // Associate parts (use getParts().addAll to work whether or not a setParts(...) exists)
            cpuFull.getParts().addAll(Arrays.asList(cpuCooler, ram, mobo, psu, ssd));

            Product gamingCpu = new Product();
            gamingCpu.setName("Gaming CPU");
            gamingCpu.setPrice(250.99);
            gamingCpu.setInv(5);
            gamingCpu.getParts().addAll(Arrays.asList(cpuCooler, ram, mobo, psu, ssd));

            Product miniLaptop = new Product();
            miniLaptop.setName("Mini Laptop");
            miniLaptop.setPrice(100.99);
            miniLaptop.setInv(5);
            miniLaptop.getParts().addAll(Arrays.asList(ram, mobo, ssd, psu));

            Product miniCpu = new Product();
            miniCpu.setName("Mini CPU");
            miniCpu.setPrice(229.99);
            miniCpu.setInv(2);
            miniCpu.getParts().addAll(Arrays.asList(cpuCooler, ram, mobo, ssd));

            Product ipadLarge = new Product();
            ipadLarge.setName("Ipad large");
            ipadLarge.setPrice(499.99);
            ipadLarge.setInv(1);
            ipadLarge.getParts().addAll(Arrays.asList(ram, mobo, ssd));

            productRepository.saveAll(Arrays.asList(cpuFull, gamingCpu, miniLaptop, miniCpu, ipadLarge));

            System.out.println("Sample inventory inserted.");
        } else {
            System.out.println("Skipping seed: inventory already present.");
        }

        // print
        System.out.println("Number of Products " + productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts " + partRepository.count());
        System.out.println(partRepository.findAll());
    }
}
