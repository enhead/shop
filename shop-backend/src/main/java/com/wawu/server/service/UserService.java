package com.wawu.server.service;

import com.wawu.common.annotation.IOC.Autowired;
import com.wawu.common.annotation.IOC.component.Service;
import com.wawu.pojo.dto.LoginDTO;
import com.wawu.pojo.vo.LoginVO;
import com.wawu.server.dao.UsersDAO;

@Service
public class UserService {
    @Autowired
    private UsersDAO usersDAO;
    public LoginVO login(LoginDTO loginDTO) {
        return null;
    }
}
