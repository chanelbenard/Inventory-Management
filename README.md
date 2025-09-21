# D287 / 4084 Inventory App — Changes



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
- Brief change: Added an About page with shop title/heading, descriptive copy, Bootstrap include, and a button linking back to the main inventory screen.
- Commit: 35ee2ac (add shop name, products and parts)
- File: src/main/java/com/example/demo/controllers/MainScreenControllerr.java
- Lines:
    - 39–42  Constructor injection for PartService & ProductService
    - 43–54  @GetMapping("/mainscreen"): loads parts/products with optional keyword filters, adds to Model, returns "mainscreen"
    - 56–59  @GetMapping("/about"): returns "about" view (About page)
- Brief change: Ensured controller exposes routes for main screen and About page; wires services; passes search keywords and list data to the Thymeleaf template.
  Commit  35ee2ac
- File: src/main/resources/templates/mainscreen.html

[C) Customize UI — shop name, product names, part names]
- Lines:
    - 14  <title>Computer Store</title>                    (shop name in page title)
    - 22  <h1>Computer Store Inventory Management</h1>     (shop name in header)
    - 30  <h1>Shop</h1>                                     (section label)
    - 32 <h2>Parts</h2>                                    (parts section label)
    - 64  <h2>Products</h2>                                 (products section label)
    - 46  <th>Name</th>                                     (parts "Name" column header)
    - 54  <td th:text="${tempPart.name}">…</td>             (displays each part name)
    - 82  <th>Name</th>                                     (products "Name" column header)
    - 90  <td th:text="${tempProduct.name}">…</td>          (displays each product name)
- Brief change: Customized the main screen to show the shop name and clearly labeled Parts/Products, including name columns that render part/product names from the model.
- Commit: 35ee2ac  (add shop name, products and parts)

[D) About navigation ( on the main screen)]
- Lines:
    - 27 <a class="btn btn-outline-primary" th:href="@{/about}">About</a>   (button linking to About page)
- Brief change: Added an About button on the main screen that routes to /about.
- Commit: 35ee2ac  
