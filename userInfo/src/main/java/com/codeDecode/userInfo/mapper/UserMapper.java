package com.codeDecode.userInfo.mapper;


import com.codeDecode.userInfo.dto.UserDto;
import com.codeDecode.userInfo.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;


@Mapper
public class UserMapper
{
//    UserMapper INSTANCE= Mappers.getMapper(UserMapper.class);

//    User mapUserDTOToUser(UserDto userDto);
//    UserDto mapUserToUserDTO(User user);

    public static UserDto userToUserDto(User user){
        UserDto dto = new UserDto();
        dto.setUserId(user.getUserId());
        dto.setUserName(user.getUserName());
        dto.setUserPassword(user.getUserPassword());
        dto.setAddress(user.getAddress());
        dto.setCity(user.getCity());
        return dto;
    }

   public  static User userDtoToUser(UserDto userDto){
        User userMapper= new User();
        userMapper.setUserName(userDto.getUserName());
        userMapper.setUserPassword(userDto.getUserPassword());
        userMapper.setAddress(userDto.getAddress());
        userMapper.setCity(userDto.getCity());

        return userMapper;
   }
}
