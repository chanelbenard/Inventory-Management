# D287 / 4084 Inventory App — Changes

http://localhost:8080/mainscreen

## Git repository URL https://gitlab.com/wgu-gitlab-environment/student-repos/cbenar7/d287-java-frameworks.git

## Git Repository History
Sep 22, 2025
Chanel Benard's avatar
added unit tests part I
Chanel Benard authored 26 minutes ago
abb874fe
Chanel Benard's avatar
added unit tests part I
Chanel Benard authored 27 minutes ago
6e004d7c
Sep 21, 2025
Chanel Benard's avatar
feat(step G): add min/max to Part + update forms, seed data, and persistence config
Chanel Benard authored 8 hours ago
ee2fb31a
Chanel Benard's avatar
use inhousePartService rename from partService and min≤inv≤max
Chanel Benard authored 9 hours ago
fa38832e
Chanel Benard's avatar
seed, add 5 parts with min/max and 5 products
Chanel Benard authored 9 hours ago
203b8ca0
Chanel Benard's avatar
add min/max fields to Part G1
Chanel Benard authored 1 day ago
d67979f5
Chanel Benard's avatar
readme. add Part F entries with line numbers
Chanel Benard authored 1 day ago
3e9f5211
Chanel Benard's avatar
add Buy Now button to products table part f
Chanel Benard authored 1 day ago
e39bdbe7
Chanel Benard's avatar
update buy
Chanel Benard authored 1 day ago
7047b748
Chanel Benard's avatar
docs(readme): add Part E Readme file updated
Chanel Benard authored 1 day ago
2373930d
Chanel Benard's avatar
seed, parts/products part E
Chanel Benard authored 1 day ago
31337c67
Chanel Benard's avatar
docs(readme): record Part D locations + commit id; add screenshot
Chanel Benard authored 1 day ago
a0553348
Sep 20, 2025
Chanel Benard's avatar
add shop name, products and parts.
Chanel Benard authored 1 day ago
35ee2ac4
Chanel Benard's avatar
Merge branch 'main' into Working
Chanel Benard authored 1 day ago
1d203422
Chanel Benard's avatar
add about page and navigation link on main screen
Chanel Benard authored 1 day ago
ce449b89




## How to Run
- IntelliJ ▶️ run `DemoApplication`
- App opens at: http://localhost:8080/mainscreen

## Where to Find My Changes



### C) Customize HTML UI (shop name, product names, part names)
Prompt: Customize the HTML user interface for the customer’s application.
File: src/main/resources/templates/mainscreen.html
Shop name (page title): line 14
<title>Computer Store</title> 
Shop name (page header): line 22
<h1>Computer Store Inventory Management</h1>
 Section label — Parts table heading: line 32
<h2>Parts</h2>
Section label — Products table heading: line 64
<h2>Products</h2>
parts “Name” column (header + data binding): lines 46 and 54
<th>Name</th> (header)
<td th:text="${tempPart.name}">1</td> (shows each part name)
Products “Name” column (header + data binding): lines 82 and 90
<th>Name</th> (header)
<td th:text="${tempProduct.name}">1</td> (shows each product name)


### D) About Page + Navigation
- File: src/main/resources/templates/about.html
- Lines:
    - 5   <title>About - Computer Store</title>
    - 10  <h1 class="mb-3">About Computer Store</h1>
    - 11–14  Descriptive paragraph about the store (products & parts)
    - 17  Back-to-Inventory link: th:href="@{/mainscreen}"
 change: Added an About page with shop title/heading, descriptive copy, Bootstrap include, and a button linking back to the main inventory screen.
Commit: 35ee2ac (add shop name, products and parts)
File: src/main/java/com/example/demo/controllers/MainScreenControllerr.java
Lines:
    - 39–42  Constructor injection for PartService & ProductService
    - 43–54  @GetMapping("/mainscreen"): loads parts/products with optional keyword filters, adds to Model, returns "mainscreen"
    - 56–59  @GetMapping("/about"): returns "about" view (About page)
change: Ensured controller exposes routes for main screen and About page; wires services; passes search keywords and list data to the Thymeleaf template.
  Commit  35ee2ac
File: src/main/resources/templates/mainscreen.html

[C) Customize UI — shop name, product names, part names]
- Lines:
  14 <title>Computer Store</title>                    
  22 <h1>Computer Store Inventory Management</h1>     (shop name in header)
  30   <h1>Shop</h1>                                     (section label)
  32<h2>Parts</h2>                                   
  64<h2>Products</h2>                                
  46 <th>Name</th>                                     
  54  <td th:text="${tempPart.name}">…</td>            
  82  <th>Name</th>           
  90  <td th:text="${tempProduct.name}">…</td>       
 change: Customized the main screen to show the shop name and clearly labeled Parts/Products, including name columns that render part/product names from the model.
Commit: 35ee2ac  (add shop name, products and parts)

[D) About navigation ( on the main screen)]
Lines:
27 <a class="btn btn-outline-primary" th:href="@{/about}">About</a>   (button linking to About page)
change: Added an About button on the main screen that routes to /about.
Commit: 35ee2ac  


# Part E parts and products, seeding.
File: src/main/java/com/example/demo/bootstrap/BootStrapData.java
Lines (start of each changed/added block):

14  @Component above BootStrapData (ensures it runs at startup)
18  Constructor injection for PartRepository, ProductRepository, OutsourcedPartRepository
27 public void run(String... args)
35  Optional print of existing outsourced parts (safe to leave)
40 System.out.println("Started in Bootstrap");
43 Conditional seed start: if (partRepository.count() == 0 && productRepository.count() == 0) {
50 Parts block start: OutsourcedPart cpuCooler = new OutsourcedPart();
73partRepository.saveAll(Arrays.asList(...));
77 Products block start: Product cpuFull = new Product();
116— productRepository.saveAll(Arrays.asList(cpuFull, gamingCpu, miniLaptop, miniCpu, ipadLarge));
121 System.out.println("Sample inventory inserted.");
124  } else { System.out.println("Skipping seed: inventory already present."); }
128 Post-seed counts/logs (prints product/part totals

implemented conditional seeding for 5 parts and products cPU Cooler, Ram, PSU, Motherboard, SSD, CPU full, Gaming CPU, Mini Laptop, Mini CPU, Ipad large
commit 31337c6

### F) “Buy Now” Button

Added a Buy Now button to each Product row
Shows a green success or red out-of-stock message at the top of the page.
File: src/main/java/com/example/demo/service/ProductService.java
Line 20 add method signature: boolean buyOne(int productId);
change: Exposes service API for purchasing a single unit of a product.

File: src/main/java/com/example/demo/service/ProductServiceImpl.java
Line 71  public boolean buyOne(int productId)
change: Looks up product, checks current inv, decrements inv by 1 if > 0, saves, returns true/false.
Handles not-found by returning false. Does NOT modify part inventories.

File: src/main/java/com/example/demo/controllers/MainScreenControllerr.java
line 68 @PostMapping("/product/{id}/buy") endpoint
 change: Calls productService.buyOne(id), sets flash attributes ('success' or 'danger'), redirects to /mainscreen.

File: src/main/resources/templates/mainscreen.html
Line 30  flash message <div> showing success/failure
Line 103 inline <form> posting to /product/${tempProduct.id}/buy with “Buy Now” button (next to Update/Delete)
 change: Adds Buy Now button in Products table and displays purchase result message.
Commit: 7047b74 

**fixed buy now button validation in addproductcontroller.java
commit 2bede019


## ---Part I --//
File: src/test/java/com/example/demo/domain/PartTest.java
New tests inside PartTest:
getAndSetMin() / getAndSetMax() — verify getters/setters.
minCannotBeNegative() / maxCannotBeNegative() — assert that @Min(0) validation rejects negative values using a Validator.
commit abb874fe





# G/H Min Max and Validation)
domain/Part.java fields min, max getters/setters
controllers/AddInhousePartController.java: returns InhousePartForm on errors and min/max/inv checks
controllers/AddOutsourcedPartController.java: min/max/inv checks before save
templates/InhousePartForm.html, OutsourcedPartForm.html: th:errors for min and max
controllers/AddProductController.java: headroom check to prevent parts less than min
