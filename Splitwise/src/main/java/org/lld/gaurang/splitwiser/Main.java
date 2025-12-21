package org.lld.gaurang.splitwiser;

import org.lld.gaurang.splitwiser.Service.SplitwiseService;
import org.lld.gaurang.splitwiser.Service.SplitwiseServiceImpl;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static void main(String[] args) throws IOException {
        SplitwiseService splitwiseService = new SplitwiseServiceImpl();
        splitwiseService.startService(args);
    }
}
