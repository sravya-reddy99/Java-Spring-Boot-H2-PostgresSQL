package com.firstproject.demo.user;

public record Address(
    String street,
    String suite,
    String city,
    String zipcode,
    Geo geo
) {

}
