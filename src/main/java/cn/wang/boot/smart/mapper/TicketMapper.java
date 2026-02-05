package cn.wang.boot.smart.mapper;

import cn.wang.boot.smart.entity.TicketDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 工单 Mapper
 */
@Mapper
public interface TicketMapper extends BaseMapper<TicketDO> {
}
