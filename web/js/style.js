document.addEventListener("DOMContentLoaded", function () {

    // Lấy tham chiếu đến nút đăng ký
    const btnRegister = document.getElementById("btnRegister");

    if (btnRegister) {
        btnRegister.addEventListener("click", function () {
            // Hành động khi click (ví dụ: cuộn đến form hoặc hiện thông báo)
            //alert("Cảm ơn bạn đã quan tâm! Chức năng đăng ký đang được cập nhật.");

            // Nếu muốn chuyển hướng:
            window.location.href = "CourseList";
        });
    }

    // Hiệu ứng hover nhẹ cho logo (tùy chọn)
    const logo = document.querySelector(".logo");
    if (logo) {
        logo.addEventListener("mouseenter", () => {
            logo.style.opacity = "0.8";
            logo.style.transition = "opacity 0.3s";
        });
        logo.addEventListener("mouseleave", () => {
            logo.style.opacity = "1";
        });
    }
});