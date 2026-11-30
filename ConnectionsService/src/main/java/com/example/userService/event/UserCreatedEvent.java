package com.example.userService.event;


import lombok.Builder;
import lombok.Data;

@Data

public class UserCreatedEvent {

    private Long userId;
    private String name;
}
//#NOTE: to make package refer to directory of one level above mention the package path with:on you own with: package.com.example.userService.event