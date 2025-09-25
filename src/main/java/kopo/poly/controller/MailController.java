package kopo.poly.controller;

import jakarta.servlet.http.HttpServletRequest;
import kopo.poly.dto.MailDTO;
import kopo.poly.dto.MailInfoDTO;
import kopo.poly.dto.MsgDTO;
import kopo.poly.service.IMailInfoService;
import kopo.poly.service.IMailService;
import kopo.poly.util.CmmUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@RequestMapping(value = "/mail")
@RequiredArgsConstructor
@Controller
public class MailController {

    private final IMailService mailService;
    private final IMailInfoService mailInfoService;

    @GetMapping(value = "mailForm")
    public String mailForm() {

        log.info("{}.mailForm Start!", this.getClass().getName());

        return "mail/mailForm";
    }

    @ResponseBody
    @PostMapping(value = "sendMail")
    public MsgDTO sendMail(HttpServletRequest request) {

        log.info("{}.sendMail Start!", this.getClass().getName());

        String msg;

        String toMail = CmmUtil.nvl(request.getParameter("toMail"));
        String title = CmmUtil.nvl(request.getParameter("title"));
        String contents = CmmUtil.nvl(request.getParameter("contents"));

        log.info("toMail : {} / title : {} / contents : {}", toMail, title, contents);

        MailDTO pDTO = new MailDTO();

        pDTO.setToMail(toMail);
        pDTO.setTitle(title);
        pDTO.setContents(contents);

        int res = mailService.doSendMail(pDTO);

        if (res == 1) {
            msg = "메일 발송하였습니다.";

        } else {
            msg = "메일 발송 실패하였습니다.";
        }

        log.info(msg);

        MsgDTO dto = new MsgDTO();
        dto.setMsg(msg);

        log.info("{}.sendMail End!", this.getClass().getName());

        return dto;
    }

    @ResponseBody
    @PostMapping(value = "mailInfoInsert")
    public MsgDTO mailInfoInsert(HttpServletRequest request) {

        log.info("{}.mailInfoInsert Start!", this.getClass().getName());

        String msg = "";
        MsgDTO dto;

        try {
            String toMail = CmmUtil.nvl(request.getParameter("toMail"));
            String title = CmmUtil.nvl(request.getParameter("title"));
            String contents = CmmUtil.nvl(request.getParameter("contents"));

            log.info(" title : {} / toMail : {} / contents : {} ",
                    title, toMail, contents);

            MailInfoDTO pDTO = new MailInfoDTO();

            pDTO.setTitle(title);
            pDTO.setToMail(toMail);
            pDTO.setContents(contents);

            mailInfoService.insertMailInfo(pDTO);

            msg = "등록되었습니다.";

        } catch (Exception e) {

            msg = "실패하였습니다. : " + e.getMessage();
            log.info(e.toString());

        } finally {

            dto = new MsgDTO();
            dto.setMsg(msg);

            log.info("{}.mailInfoInsert End!", this.getClass().getName());
        }

        return dto;
    }

    @GetMapping(value = "mailInfoList")
    public String mailInfoList (ModelMap model)
            throws Exception {

        log.info("{}.mailInfoList Start!", this.getClass().getName());

        List<MailInfoDTO> rList = Optional.ofNullable(mailInfoService.getMailInfoList())
                .orElseGet(ArrayList::new);

        model.addAttribute("rList", rList);

        log.info(this.getClass().getName() + " mailInfoList End!");

        return "mail/mailList";
    }

    @GetMapping(value = "mailInfo")
    public String noticeInfo(HttpServletRequest request, ModelMap model) throws Exception {

        log.info("{}.mailInfo Start!", this.getClass().getName());

        String nSeq = CmmUtil.nvl(request.getParameter("nSeq"));

        log.info("nSeq : {} ", nSeq);

        MailInfoDTO pDTO = new MailInfoDTO();
        pDTO.setMailSeq(Integer.parseInt(nSeq));

        MailInfoDTO rDTO = Optional.ofNullable(mailInfoService.getMailInfo(pDTO,true))
                .orElseGet(MailInfoDTO::new);

        model.addAttribute("rDTO", rDTO);

        log.info("{}.mailInfo End!", this.getClass().getName());

        return "mail/mailInfo";
    }
    @ResponseBody
    @PostMapping(value = "mailInfoDelete")
    public MsgDTO mailInfoDelete(HttpServletRequest request) {

        log.info("{}.mailInfoDelete Start!", this.getClass().getName());

        String msg = "";
        MsgDTO dto;

        try {
            String nSeq = CmmUtil.nvl(request.getParameter("nSeq"));

            log.info("nSeq : {} ", nSeq);

            MailInfoDTO pDTO = new MailInfoDTO();
            pDTO.setMailSeq(Integer.parseInt(nSeq));

            mailInfoService.deleteMailInfo(pDTO);

            msg = "삭제되었습니다.";

        } catch (Exception e) {
            msg = "실패하였습니다. : " + e.getMessage();
            log.info(e.toString());

        } finally {
            dto = new MsgDTO();
            dto.setMsg(msg);

            log.info("{}.mailInfoDelete End!", this.getClass().getName());

        }

        return dto;
    }
}
