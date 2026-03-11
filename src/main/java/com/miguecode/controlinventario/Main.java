package com.miguecode.controlinventario;

import com.miguecode.controlinventario.controller.InventoryController;
import com.miguecode.controlinventario.controller.MainController;
import com.miguecode.controlinventario.controller.SaleController;

public class Main {
    static void main() {
        new MainController(new InventoryController(), new SaleController()).run();
    }
}
