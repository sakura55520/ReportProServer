package dataunity.core.mappers;

import com.baomidou.dynamic.datasource.annotation.DS;
import dataunity.core.entity.ExternalSystemTokenDo;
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
public interface ExternalSystemTokenMapper extends CRUDMapper {
    @Select("select * from common_external_system_token where token = #{token} limit 1")
    ExternalSystemTokenDo getExternalSystemToken(@Param("token") String token);
}