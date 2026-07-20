package com.example.dclassicsbooks;

public class StoreGroup {
    int img1, img2;
    String name1, name2;
    String addr1, addr2;
    String phone1, phone2;

    public StoreGroup(int img1, String name1, String addr1, String phone1,
                      int img2, String name2, String addr2, String phone2) {
        this.img1 = img1;
        this.name1 = name1;
        this.addr1 = addr1;
        this.phone1 = phone1;

        this.img2 = img2;
        this.name2 = name2;
        this.addr2 = addr2;
        this.phone2 = phone2;
    }
}