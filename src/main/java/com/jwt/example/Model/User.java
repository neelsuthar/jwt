package com.jwt.example.Model;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Data
@ToString
public class User {
    private String id;
    private String username;
    private String email;

}
