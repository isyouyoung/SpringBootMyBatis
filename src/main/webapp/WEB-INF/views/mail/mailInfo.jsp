<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ page import="kopo.poly.dto.MailInfoDTO" %>
<%@ page import="kopo.poly.util.CmmUtil" %>
<%
    // MailInfoController 함수에서 model 객체에 저장된 값 불러오기
    MailInfoDTO rDTO = (MailInfoDTO) request.getAttribute("rDTO");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>게시판 글보기</title>
    <link rel="stylesheet" href="/css/table.css"/>
    <script type="text/javascript" src="/js/jquery-3.6.0.min.js"></script>
    <script>
        // 현재 글번호, 자바에서 받을 변수들은 자바스크립트 변수로 저장하면 편함
        const nSeq = "<%=rDTO.getMailSeq()%>";

        // HTML로딩이 완료되고, 실행됨
        $(document).ready(function () {


            // 버튼 클릭했을때, 발생되는 이벤트 생성함(onclick 이벤트와 동일함)
            $("#btnDelete").on("click", function () {
                doDelete(); // 공지사항 수정하기 실행
            })

            // 버튼 클릭했을때, 발생되는 이벤트 생성함(onclick 이벤트와 동일함)
            $("#btnList").on("click", function () {
                location.href = "/mail/mailInfoList"; // 공지사항 리스트 이동
            })
        })



        //삭제하기
        function doDelete() {
            if (confirm("작성한 글을 삭제하시겠습니까?")) {

                    // Ajax 호출해서 글 삭제하기
                $.ajax({
                        url: "/mail/mailInfoDelete",
                        type: "post",
                        dataType: "JSON",
                        data: { nSeq: nSeq }, // JSON.stringify 제거
                        success:
                            function (json) { // /MailInfo/MailInfoDelete 호출이 성공했다면..
                                alert(json.msg); // 메시지 띄우기
                                location.href = "/mail/mailInfoList"; // 공지사항 리스트 이동
                            }
                    }
                )

            }
        }
    </script>
</head>
<body>
<h2>공지사항 상세보기</h2>
<hr/>
<br/>
<div class="divTable minimalistBlack">
    <div class="divTableBody">
        <div class="divTableRow">
            <div class="divTableCell">제목
            </div>
            <div class="divTableCell"><%=CmmUtil.nvl(rDTO.getTitle())%>
            </div>
        </div>

        <div class="divTableRow">
            <div class="divTableCell">발송일
            </div>
            <div class="divTableCell"><%=CmmUtil.nvl(rDTO.getSendDt())%>
            </div>
        </div>
        <div class="divTableRow">
            <div class="divTableCell">받는사람
            </div>
            <div class="divTableCell"><%=CmmUtil.nvl(rDTO.getToMail())%>
            </div>
        </div>
        <div class="divTableRow">
            <div class="divTableCell">내용
            </div>
            <div class="divTableCell"><%=CmmUtil.nvl(rDTO.getContents())%>
            </div>
        </div>
    </div>
</div>
<div>

    <button id="btnDelete" type="button">삭제</button>
    <button id="btnList" type="button">목록</button>
</div>
</body>
</html>

