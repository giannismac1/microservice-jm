package com.techie.microservices.inventory;

import com.techie.microservices.inventory.model.Inventory;
import com.techie.microservices.inventory.repository.InventoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServerApplication.class, args);

	}
	@Bean
	public CommandLineRunner CommandLineRunner (InventoryRepository inventoryRepository){


		return args -> {
			Inventory inventory = new Inventory();
			inventory.setSkuCode("test");
			inventory.setQuantity(0);
			inventoryRepository.save(inventory);

			Inventory inventory1 = new Inventory();
			inventory1.setSkuCode("iphone");
			inventory1.setQuantity(1);
			inventoryRepository.save(inventory1);
		};
	}

}
