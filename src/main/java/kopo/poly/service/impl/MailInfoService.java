package kopo.poly.service.impl;

import kopo.poly.dto.MailInfoDTO;
import kopo.poly.mapper.IMailInfoMapper;
import kopo.poly.service.IMailInfoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Service
public class MailInfoService implements IMailInfoService {

    private final IMailInfoMapper mailInfoMapper;

    @Override
    public List<MailInfoDTO> getMailInfoList() throws Exception {

        log.info("{}.getMailInfoList start!", this.getClass().getName());

        return mailInfoMapper.getMailInfoList();
    }

    @Transactional
    @Override
    public MailInfoDTO getMailInfo(MailInfoDTO pDTO, boolean type) throws Exception {

        log.info("{}.getMailInfo start!", this.getClass().getName());

        return mailInfoMapper.getMailInfo(pDTO);
    }

    @Transactional
    @Override
    public void insertMailInfo(MailInfoDTO pDTO) throws Exception {

        log.info("{}.insertMailInfo start!", this.getClass().getName());

        mailInfoMapper.insertMailInfo(pDTO);
    }

    @Transactional
    @Override
    public void deleteMailInfo(MailInfoDTO pDTO) throws Exception {

        log.info("{}.deleteMailInfo start!", this.getClass().getName());

        mailInfoMapper.deleteMailInfo(pDTO);
    }
}
