package in.rupesh.Employee_CRUD.service;

import in.rupesh.Employee_CRUD.dto.EmployeeRequestDto;
import in.rupesh.Employee_CRUD.dto.EmployeeResponseDto;
import in.rupesh.Employee_CRUD.entity.Employee;
import in.rupesh.Employee_CRUD.mapper.EmployeeMapper;
import in.rupesh.Employee_CRUD.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import javax.management.RuntimeErrorException;
import java.util.List;

@Service
public class EmployeeService {
    private final  EmployeeRepository repository;
    private final  EmployeeMapper mapper;

    public EmployeeService(EmployeeRepository repository, EmployeeMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    //CREATE
    public EmployeeResponseDto create(EmployeeRequestDto dto)
    {
        Employee employee = mapper.toEntity(dto);
        Employee savedEmployee = repository.save(employee);
        return mapper.toResponseDto(savedEmployee);
    }
    //READ
    public List<EmployeeResponseDto> readAll()
    {
        return repository.findAll()
                .stream()
                .map(mapper :: toResponseDto)
                .toList();
    }
    //READBYID
    public EmployeeResponseDto readById(int id)
    {
        Employee employee = repository.
            findById(id).orElseThrow(()-> new RuntimeException("Employee Not Found"));
        return mapper.toResponseDto(employee);
    }
    //UPDATE
    public EmployeeResponseDto update(int id ,EmployeeRequestDto dto){
        Employee employee= repository.findById(id)
                .orElseThrow(()->new RuntimeException("Employee not found"));
         mapper.updateEmployee(dto,employee);
         Employee updatedEmployee = repository.save(employee);
        return  mapper.toResponseDto(updatedEmployee);
    }
    //DELETE
    public void delete(int id)
    {
        if(repository.existsById(id))
        {
             repository.deleteById(id);
        }
    }
}
