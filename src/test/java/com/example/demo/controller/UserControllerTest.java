package com.example.demo.controller;

import com.example.demo.entity.AppUser;
import com.example.demo.serivce.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.util.Arrays;
import java.util.Optional;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import com.fasterxml.jackson.databind.ObjectMapper;


// @WebMvcTest(UserController.class)
// class UserControllerTest {

//     @Autowired
//     private MockMvc mockMvc;

//     @MockBean
//     private UserService userService;

//     private AppUser user;

//     @BeforeEach
//     void setUp() {
//         user = new AppUser();
//         user.setId(1L);
//         user.setUsername("testuser");
//         user.setPassword("password");
//     }

//     @Test
//     void testCreateUser() throws Exception {
//         when(userService.saveUser(ArgumentMatchers.any(AppUser.class))).thenReturn(user);

//         mockMvc.perform(post("/api/users")
//                 .contentType(MediaType.APPLICATION_JSON)
//                 .content(new ObjectMapper().writeValueAsString(user)))
//                 .andExpect(status().isOk())
//                 .andExpect(jsonPath("$.id").value(user.getId()))
//                 .andExpect(jsonPath("$.username").value(user.getUsername()));
//     }

//     @Test
//     void testGetAllUsers() throws Exception {
//         when(userService.getAllUsers()).thenReturn(Arrays.asList(user));

//         mockMvc.perform(get("/api/users"))
//                 .andExpect(status().isOk())
//                 .andExpect(jsonPath("$[0].id").value(user.getId()))
//                 .andExpect(jsonPath("$[0].username").value(user.getUsername()));
//     }

//     @Test
//     void testGetUserById() throws Exception {
//         when(userService.getUserById(1L)).thenReturn(user);

//         mockMvc.perform(get("/api/users/1"))
//                 .andExpect(status().isOk())
//                 .andExpect(jsonPath("$.id").value(user.getId()))
//                 .andExpect(jsonPath("$.username").value(user.getUsername()));
//     }

//     @Test
//     void testDeleteUser() throws Exception {
//         doNothing().when(userService).deleteUserById(1L);

//         mockMvc.perform(delete("/api/users/1"))
//                 .andExpect(status().isOk());

//         verify(userService, times(1)).deleteUserById(1L);
//     }
// }