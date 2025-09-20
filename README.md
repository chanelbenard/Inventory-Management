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

