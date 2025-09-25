package kopo.poly.service;

import kopo.poly.dto.MailInfoDTO;

import java.util.List;

public interface IMailInfoService {

    List<MailInfoDTO> getMailInfoList() throws Exception;

    MailInfoDTO getMailInfo(MailInfoDTO pDTO, boolean type) throws Exception;

    void insertMailInfo(MailInfoDTO pDTO) throws Exception;
    
    void deleteMailInfo(MailInfoDTO pDTO) throws Exception;
    
}
