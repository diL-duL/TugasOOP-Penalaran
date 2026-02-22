# Setup JavaFX 25 ke IntelliJ

### 1. Konfigurasi Library
Buka **File** -> **Project Structure** -> **Libraries**. Tambahkan **JavaFX 25 SDK** dengan mengarahkan ke folder `lib`.

### 2. VM Options
Buka **Run** -> **Edit Configurations...** dan tambahkan perintah berikut pada **VM options**:

**Linux/Mac:**
--module-path /path/to/javafx-sdk-25.0.2/lib --add-modules javafx.controls,javafx.fxml

**Windows:**
--module-path "\path\to\javafx-sdk-25.0.2\lib" --add-modules javafx.controls,javafx.fxml