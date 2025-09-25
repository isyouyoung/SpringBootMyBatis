package kopo.poly.service;

import kopo.poly.dto.NoticeDTO;

import java.util.List;

public interface INoticeService {

    List<NoticeDTO> getNoticeList() throws Exception;

    NoticeDTO getNoticeInfo(NoticeDTO pDTO, boolean type) throws Exception;

    void insertNoticeInfo(NoticeDTO pDTO) throws Exception;

    void updateNoticeInfo(NoticeDTO pDTO) throws Exception;

    void deleteNoticeInfo(NoticeDTO pDTO) throws Exception;


//    void updateNoticeUserId(String userId) throws Exception;

}
//
//NoticeDTO pDTO = new NoticeDTO();
//            pDTO.setUserId(userId);
//            pDTO.setNoticeSeq(nSeq);
//            pDTO.setTitle(title);
//            pDTO.setNoticeYn(noticeYn);
//            pDTO.setContents(contents);
//
//NoticeDTO dto = new NoticeDTO();
//            dto.setUserId(userId);
//            dto.setNoticeSeq(nSeq);
//            dto.setTitle(title);
//            dto.setNoticeYn(noticeYn);
//            dto.setContents(contents);

//noticeService.insertNoticeInfo(pDTO);
//noticeService.insertNoticeInfo(dto);