<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="kopo.poly.util.CmmUtil" %>
<%@ page import="kopo.poly.dto.MailInfoDTO" %>
<%
    // NoticeController 함수에서 model 객체에 저장된 값 불러오기
    List<MailInfoDTO> rList = (List<MailInfoDTO>) request.getAttribute("rList");
%>
<!DOCTYPE html>
<html lang="en" xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>공지 리스트</title>
    <link rel="stylesheet" href="/css/table.css"/>
    <script type="text/javascript">

        //상세보기 이동
        function doDetail(seq) {
            location.href = "/mail/mailInfo?nSeq=" + seq;
        }

    </script>
</head>
<body>
<h2>공지사항</h2>
<hr/>
<br/>
<div class="divTable minimalistBlack">
    <div class="divTableHeading">
        <div class="divTableRow">
            <div class="divTableHead">메일번호</div>
            <div class="divTableHead">제목</div>
            <div class="divTableHead">받는이</div>
            <div class="divTableHead">발송일</div>
        </div>
    </div>
    <div class="divTableBody">
        <%
            for (MailInfoDTO dto : rList) {
        %>
        <div class="divTableRow">

            <div class="divTableCell"
                 onclick="doDetail('<%=dto.getMailSeq()%>')">   <%=dto.getMailSeq()%>
            </div>
            <div class="divTableCell"><%=CmmUtil.nvl(dto.getTitle())%>
            </div>
            <div class="divTableCell"><%=CmmUtil.nvl(dto.getToMail())%>
            </div>
            <div class="divTableCell"><%=CmmUtil.nvl(dto.getSendDt())%>
            </div>
        </div>
        <%
            }
        %>
    </div>
</div>
</body>
</html>
