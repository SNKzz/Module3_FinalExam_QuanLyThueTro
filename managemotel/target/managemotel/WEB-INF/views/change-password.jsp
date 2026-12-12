<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
        <!DOCTYPE html>
        <html lang="vi">

        <head>
            <meta charset="UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1.0">
            <title>Đổi mật khẩu - Quản lý nhà trọ</title>
            <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/theme.css">
            <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/rental-form.css">
        </head>

        <body>
            <div class="form-card">
                <div class="form-card-header">
                    <div class="form-badge">
                        <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor"
                            stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
                            <rect x="3" y="11" width="18" height="11" rx="2" ry="2"></rect>
                            <path d="M7 11V7a5 5 0 0 1 10 0v4"></path>
                        </svg>
                        <span>Bảo mật tài khoản</span>
                    </div>
                    <h2 class="gradient-title">Đổi mật khẩu</h2>
                    <p class="form-card-subtitle">Cập nhật mật khẩu mới cho tài khoản quản trị</p>
                </div>

                <c:if test="${not empty successMessage}">
                    <div class="msg-box">${successMessage}</div>
                </c:if>

                <c:if test="${not empty errors}">
                    <div class="error-box">
                        <ul>
                            <c:forEach var="err" items="${errors}">
                                <li>${err}</li>
                            </c:forEach>
                        </ul>
                    </div>
                </c:if>

                <form action="${pageContext.request.contextPath}/profile/change-password" method="post">
                    <div class="form-group">
                        <label for="currentPassword">
                            <svg class="label-icon" width="15" height="15" viewBox="0 0 24 24" fill="none"
                                stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"
                                aria-hidden="true">
                                <rect x="3" y="11" width="18" height="11" rx="2" ry="2"></rect>
                                <path d="M7 11V7a5 5 0 0 1 10 0v4"></path>
                            </svg>
                            <span>Mật khẩu hiện tại</span>
                        </label>
                        <div class="input-icon-wrap">
                            <svg class="input-leading-icon" width="17" height="17" viewBox="0 0 24 24" fill="none"
                                stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"
                                aria-hidden="true">
                                <rect x="3" y="11" width="18" height="11" rx="2" ry="2"></rect>
                                <path d="M7 11V7a5 5 0 0 1 10 0v4"></path>
                            </svg>
                            <input type="password" id="currentPassword" name="currentPassword"
                                placeholder="Nhập mật khẩu hiện tại">
                        </div>
                    </div>

                    <div class="form-group">
                        <label for="newPassword">
                            <svg class="label-icon" width="15" height="15" viewBox="0 0 24 24" fill="none"
                                stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"
                                aria-hidden="true">
                                <path
                                    d="M21 2l-2 2m-7.61 7.61a5.5 5.5 0 1 1-7.778 7.778 5.5 5.5 0 0 1 7.777-7.777zm0 0L15.5 7.5m0 0l3 3L22 7l-3-3m-3.5 3.5L19 4">
                                </path>
                            </svg>
                            <span>Mật khẩu mới</span>
                        </label>
                        <div class="input-icon-wrap">
                            <svg class="input-leading-icon" width="17" height="17" viewBox="0 0 24 24" fill="none"
                                stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"
                                aria-hidden="true">
                                <path
                                    d="M21 2l-2 2m-7.61 7.61a5.5 5.5 0 1 1-7.778 7.778 5.5 5.5 0 0 1 7.777-7.777zm0 0L15.5 7.5m0 0l3 3L22 7l-3-3m-3.5 3.5L19 4">
                                </path>
                            </svg>
                            <input type="password" id="newPassword" name="newPassword" placeholder="Ít nhất 6 ký tự">
                        </div>
                    </div>

                    <div class="form-group">
                        <label for="confirmPassword">
                            <svg class="label-icon" width="15" height="15" viewBox="0 0 24 24" fill="none"
                                stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"
                                aria-hidden="true">
                                <polyline points="20 6 9 17 4 12"></polyline>
                            </svg>
                            <span>Xác nhận mật khẩu mới</span>
                        </label>
                        <div class="input-icon-wrap">
                            <svg class="input-leading-icon" width="17" height="17" viewBox="0 0 24 24" fill="none"
                                stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"
                                aria-hidden="true">
                                <polyline points="20 6 9 17 4 12"></polyline>
                            </svg>
                            <input type="password" id="confirmPassword" name="confirmPassword"
                                placeholder="Nhập lại mật khẩu mới">
                        </div>
                    </div>

                    <div class="form-actions">
                        <button type="submit" class="btn btn-primary">
                            <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor"
                                stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
                                <polyline points="20 6 9 17 4 12"></polyline>
                            </svg>
                            <span>Xác nhận đổi mật khẩu</span>
                        </button>
                        <a href="${pageContext.request.contextPath}/rentals" class="btn btn-secondary">
                            <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor"
                                stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
                                <line x1="19" y1="12" x2="5" y2="12"></line>
                                <polyline points="12 19 5 12 12 5"></polyline>
                            </svg>
                            <span>Quay lại</span>
                        </a>
                    </div>
                </form>
            </div>
        </body>

        </html>