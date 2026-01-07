package controller;

import model.Staff;
import util.CSVReader;

import java.util.ArrayList;
import java.util.List;

public class StaffController {

    public List<Staff> getAllStaff() {

        List<Staff> staffList = new ArrayList<>();

        List<String[]> rows = CSVReader.read("data/staff.csv");

        for (String[] row : rows) {
            staffList.add(new Staff(
                    row[0],  // staffId
                    row[1],  // name
                    row[2]   // role
            ));
        }

        return staffList;
    }
}
