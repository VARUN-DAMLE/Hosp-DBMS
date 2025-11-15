<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Invoice</title>
    <script type="text/javascript">
        // Function to add a new product form
        function addProductForm() {
            // Get the container where forms are added
            var container = document.getElementById("productForms");

            // Create a new form element (copy structure of an existing product form)
            var newForm = document.createElement("div");
            newForm.className = "product-form";

            // Add product fields
            newForm.innerHTML = `
                <label for="productName">Product Name:</label>
                <input type="text" name="productName[]" required>

                <label for="productPrice">Price:</label>
                <input type="number" name="productPrice[]" required>

                <label for="productQuantity">Quantity:</label>
                <input type="number" name="productQuantity[]" required onchange="updateProductTotal(this)">

                <label for="productTotal">Total:</label>
                <input type="number" name="productTotal[]" readonly>

                <button type="button" onclick="deleteProductForm(this)">Delete Item</button>

                <hr>
            `;

            // Append the new form to the container
            container.appendChild(newForm);
        }

        // Function to update the total price for each item based on quantity and price
        function updateProductTotal(element) {
            // Find the current form (the parent div of the element)
            var form = element.closest('.product-form');

            // Get the price and quantity fields within the same form
            var price = form.querySelector('input[name="productPrice[]"]').value;
            var quantity = form.querySelector('input[name="productQuantity[]"]').value;
            var totalField = form.querySelector('input[name="productTotal[]"]');

            // Calculate the total and set the value
            totalField.value = price * quantity;
        }

        // Function to delete the product form
        function deleteProductForm(button) {
            // Find the parent form that contains the button
            var form = button.closest('.product-form');
            
            // Remove the form from the DOM
            form.remove();
        }
    </script>
</head>
<body>
    <h1>Create Invoice</h1>

    <form action="submitInvoice.jsp" method="post">
        <h3>Invoice Details</h3>
        <label for="customerName">Customer Name:</label>
        <input type="text" name="customerName" required><br>

        <h3>Products</h3>
        <div id="productForms">
            <!-- Initial product form structure -->
            <div class="product-form">
                <label for="productName">Product Name:</label>
                <input type="text" name="productName[]" required>

                <label for="productPrice">Price:</label>
                <input type="number" name="productPrice[]" required>

                <label for="productQuantity">Quantity:</label>
                <input type="number" name="productQuantity[]" required onchange="updateProductTotal(this)">

                <label for="productTotal">Total:</label>
                <input type="number" name="productTotal[]" readonly>

                <button type="button" onclick="deleteProductForm(this)">Delete Item</button>

                <hr>
            </div>
        </div>

        <button type="button" onclick="addProductForm()">Add Product</button>
        <br>
        <button type="submit">Submit Invoice</button>
    </form>
</body>
</html>
