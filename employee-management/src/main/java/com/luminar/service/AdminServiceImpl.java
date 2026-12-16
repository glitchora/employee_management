package com.luminar.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.Admin;
import com.luminar.repository.AdminRepository;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminRepository repository;

    @Override
    public Admin login(String email, String password) {
        return repository.findByEmailAndPassword(email, password);
    }
}
