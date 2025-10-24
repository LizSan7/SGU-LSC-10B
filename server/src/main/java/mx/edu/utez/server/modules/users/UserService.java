package mx.edu.utez.server.modules.users;

import mx.edu.utez.server.utils.APIResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLException;
import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Transactional
    public APIResponse findAll() {
        List<BeanUser> users = userRepository.findAll();
        return new APIResponse("Operacion exitosa", users, false, HttpStatus.OK);
    }

    @Transactional(readOnly = true)
    public APIResponse findById(Long id) {
        try{
            BeanUser found = userRepository.findById(id).orElse(null);
            if (found == null){
                return new APIResponse("Usuario no encontrado", true, HttpStatus.NOT_FOUND);
            }
            return new APIResponse("Usuario encontrado", found,true, HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
            return new APIResponse("No se pudo consultar al usuario", true, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public APIResponse save(BeanUser payload){
        try{
            BeanUser saved = userRepository.save(payload);

            userRepository.save(saved);

            return new APIResponse("Operacion exitosa", false, HttpStatus.CREATED);
        }catch(Exception e){
            e.printStackTrace();
            return new APIResponse("No se pudo registrar la cede", true, HttpStatus.INTERNAL_SERVER_ERROR);

        }
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public APIResponse update(BeanUser payload){
        try{
            if(userRepository.findById(payload.getId()).isEmpty()){
                return new APIResponse("Cede no encontrada", true, HttpStatus.NOT_FOUND);
            }

            userRepository.save(payload);
            return new APIResponse("Operación exitosa", false, HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
            return new APIResponse("No se pudo actualizar la cede", true, HttpStatus.INTERNAL_SERVER_ERROR);

        }
    }

    @Transactional(rollbackFor = {SQLException.class, Exception.class})
    public APIResponse remove(BeanUser payload){
        try{
            if(userRepository.findById(payload.getId()).isEmpty()){
                return new APIResponse("Cede no encontrada", true, HttpStatus.NOT_FOUND);
            }

            userRepository.deleteById(payload.getId());
            return new APIResponse("Operación exitosa", false, HttpStatus.OK);
        }catch(Exception e){
            e.printStackTrace();
            return new APIResponse("No se pudo eliminar la cede", true, HttpStatus.INTERNAL_SERVER_ERROR);

        }
    }
}