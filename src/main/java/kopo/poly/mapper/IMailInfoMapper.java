package kopo.poly.mapper;

import kopo.poly.dto.MailInfoDTO;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface IMailInfoMapper {

    List<MailInfoDTO> getMailInfoList() throws Exception;

    void insertMailInfo(MailInfoDTO pDTO) throws Exception;

    MailInfoDTO getMailInfo(MailInfoDTO pDTO) throws Exception;

    void deleteMailInfo(MailInfoDTO pDTO) throws Exception;

}
