package dataunity.core.mappers;

import com.baomidou.dynamic.datasource.annotation.DS;
import dataunity.core.entity.MesUserDo;
import dataunity.core.mappers.ext.CRUDMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * @Author wupeng
 * @Description //TODO
 * @Date 14:26 2025/4/21
 * @Param
 * @return
 **/

@DS("mes")
@Mapper
public interface MesUserMapper extends CRUDMapper {
    @Select("select * from auth_user where id = #{userId} limit 1")
    MesUserDo getMesUserById(@Param("userId") Long userId);
    @Select("select * from auth_user where login_name = #{userName} limit 1")
    MesUserDo getMesUserByName(@Param("userName") String userName);
}