package com.br.hodrics.store.users.services;

import com.br.hodrics.deps.dtos.products.ProductDTO;
import com.br.hodrics.deps.dtos.user.UserDTO;
import com.br.hodrics.deps.exceptions.IntegrationException;
import com.br.hodrics.deps.services.aws.dynamo.UserDynamoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;

@Service
public class MsUserService {

    private static final Logger log = LoggerFactory.getLogger(MsUserService.class);
    private final UserDynamoService serviceDynamo;

    public MsUserService(UserDynamoService serviceDynamo) {
        this.serviceDynamo = serviceDynamo;
    }

    public List<UserDTO> findAll(){
        try{
        return serviceDynamo.getAll();
        } catch (Exception e){
            log.error("MsUserService error when findAll users" , e);
            throw new IntegrationException("MsUserService error when findAll");
        }
    }

    public UserDTO findById(String id){
        try{
        return serviceDynamo.findById(id);
        } catch (Exception e){
            log.error("MsUserService error when find user by id {}" , id, e);
            throw new IntegrationException("MsUserService error when find user by id %s".formatted(id));
        }
    }

    public void delete(String id){
        try{
        serviceDynamo.delete(id);
        } catch (Exception e){
            log.error("MsUserService  error when delete user {}" , id, e);
            throw new IntegrationException("MsUserService  error when delete user id : %s".formatted(id));
        }
    }

    public UserDTO update(String id, UserDTO userDTO){
        try {
            return this.serviceDynamo.update(id, userDTO);
        } catch (Exception e){
            log.error("MsProductService error when update user {}" , id, e);
            throw new IntegrationException("MsUserService  error when update user id : %s".formatted(id));
        }
    }

    public UserDTO create(UserDTO userDTO) {
        log.info("MsUSerService create user start {}", userDTO);
        try {
           return serviceDynamo.create(userDTO);
        }catch (Exception e){
            log.error("MsUSerService error when create new user {}" , userDTO, e);
            throw new IntegrationException("MsProductService error when create new product");
        }
    }
}
