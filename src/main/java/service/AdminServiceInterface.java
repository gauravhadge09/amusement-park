package service;


import java.util.List;

import entity.Admin;



public interface AdminServiceInterface {

    Admin insertAdmin(Admin admin);
    public List<Admin> getAllAdmin();
    Admin getById(String userName);
    Admin updateAdmin(Admin admin, String userName) ;
    public void deleteAdmin(String userName);



}