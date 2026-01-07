package com.frankmoley.lil.room_web_app.web.model;

import com.frankmoley.lil.room_web_app.data.entity.Position;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Staff {
    private UUID id;
    private String firstName;
    private String lastName;
    private String position;
}
