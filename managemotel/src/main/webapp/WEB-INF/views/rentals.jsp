<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
        <!DOCTYPE html>
        <html lang="vi">

        <head>
            <meta charset="UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1.0">
            <title>Quản lý phòng trọ</title>
            <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/theme.css">
            <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/rentals.css">
        </head>

        <body>
            <c:set var="adminDisplayName"
                value="${not empty sessionScope.loggedInAdmin and not empty sessionScope.loggedInAdmin.fullName ? sessionScope.loggedInAdmin.fullName : sessionScope.approverName}" />

            <div class="container">
                <div class="header">
                    <div>
                        <h2 class="gradient-title brand-title">Hệ thống Quản lý Nhà trọ</h2>
                        <p class="brand-subtitle">Bảng điều khiển phòng trống, hợp đồng thuê &amp; trạng thái vận hành
                        </p>
                    </div>

                    <div class="profile-wrapper" id="profileWrapper">
                        <button type="button" class="profile-btn" id="profileBtn" onclick="toggleProfileMenu(event)"
                            aria-expanded="false" aria-controls="profileMenu">
                            <span class="avatar-circle" aria-hidden="true">
                                <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor"
                                    stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round">
                                    <path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"></path>
                                    <circle cx="12" cy="7" r="4"></circle>
                                </svg>
                            </span>
                            <span>Xin chào,
                                <c:out value="${not empty adminDisplayName ? adminDisplayName : 'Admin'}" />
                            </span>
                            <svg class="chevron-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor"
                                stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round">
                                <polyline points="6 9 12 15 18 9"></polyline>
                            </svg>
                        </button>

                        <div class="profile-menu" id="profileMenu" role="menu">
                            <a href="${pageContext.request.contextPath}/profile/edit" class="profile-menu-item"
                                role="menuitem">
                                <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor"
                                    stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
                                    <path d="M11 4H4a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-7"></path>
                                    <path d="M18.5 2.5a2.121 2.121 0 0 1 3 3L12 15l-4 1 1-4 9.5-9.5z"></path>
                                </svg>
                                <span>Sửa hồ sơ</span>
                            </a>
                            <a href="${pageContext.request.contextPath}/profile/change-password"
                                class="profile-menu-item" role="menuitem">
                                <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor"
                                    stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
                                    <rect x="3" y="11" width="18" height="11" rx="2" ry="2"></rect>
                                    <path d="M7 11V7a5 5 0 0 1 10 0v4"></path>
                                </svg>
                                <span>Đổi mật khẩu</span>
                            </a>
                            <div class="menu-divider"></div>
                            <button type="button" class="profile-menu-item logout-item" role="menuitem"
                                onclick="openLogoutModal()">
                                <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor"
                                    stroke-width="2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
                                    <path d="M9 21H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h4"></path>
                                    <polyline points="16 17 21 12 16 7"></polyline>
                                    <line x1="21" y1="12" x2="9" y2="12"></line>
                                </svg>
                                <span>Đăng xuất</span>
                            </button>
                        </div>
                    </div>
                </div>

                <c:if test="${msg == 'created'}">
                    <div class="msg-box">Tạo mới thông tin thuê phòng thành công!</div>
                </c:if>
                <c:if test="${msg == 'deleted'}">
                    <div class="msg-box">Xóa thông tin thuê phòng thành công!</div>
                </c:if>
                <c:if test="${msg == 'updated'}">
                    <div class="msg-box">Cập nhật thông tin thuê phòng thành công!</div>
                </c:if>

                <!-- 3 TAB CHÍNH -->
                <div class="tabs">
                    <button type="button" class="tab-btn active" data-tab="tab-all"
                        onclick="switchTab('tab-all', this)">Tất cả các phòng</button>
                    <button type="button" class="tab-btn" data-tab="tab-rented"
                        onclick="switchTab('tab-rented', this)">Những phòng đang được thuê</button>
                    <button type="button" class="tab-btn" data-tab="tab-available"
                        onclick="switchTab('tab-available', this)">Những phòng đang trống</button>
                </div>

                <!-- TAB 1: TẤT CẢ CÁC PHÒNG -->
                <div id="tab-all" class="tab-panel active">
                    <table>
                        <thead>
                            <tr>
                                <th>Mã phòng</th>
                                <th>Trạng thái</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="room" items="${allRooms}">
                                <tr>
                                    <td><span class="room-code-badge">PT-${String.format('%03d', room.id)}</span></td>
                                    <td><span
                                            class="status-badge ${room.status == 'Đang thuê' ? 'status-rented' : ''}">${room.status}</span>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>

                <!-- TAB 2: NHỮNG PHÒNG ĐANG ĐƯỢC THUÊ -->
                <div id="tab-rented" class="tab-panel">
                    <div class="toolbar">
                        <form class="search-form" action="${pageContext.request.contextPath}/rentals" method="get">
                            <input type="text" name="keyword" value="${keyword}"
                                placeholder="Tìm theo mã phòng, tên, SĐT...">
                            <button type="submit" class="btn btn-primary">Tìm kiếm</button>
                            <c:if test="${not empty keyword}">
                                <a href="${pageContext.request.contextPath}/rentals?tab=rented"
                                    class="btn btn-secondary">Xóa
                                    lọc</a>
                            </c:if>
                        </form>

                        <button type="button" class="btn btn-danger" onclick="openDeleteModal()">Xóa đã chọn</button>
                    </div>

                    <form id="deleteForm" action="${pageContext.request.contextPath}/rentals/delete" method="post">
                        <div id="hiddenRoomIdsContainer"></div>
                        <table>
                            <thead>
                                <tr>
                                    <th style="width: 40px;"><input type="checkbox" id="checkAll"
                                            onclick="toggleAll(this)"></th>
                                    <th>Mã phòng</th>
                                    <th>Tên người thuê</th>
                                    <th>Số điện thoại</th>
                                    <th>Ngày bắt đầu</th>
                                    <th>Thanh toán</th>
                                    <th>Người duyệt</th>
                                    <th>Ghi chú</th>
                                    <th>Thao tác</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:choose>
                                    <c:when test="${empty rentals}">
                                        <tr>
                                            <td colspan="9" style="text-align: center;">Không có dữ liệu phòng đang
                                                thuê.</td>
                                        </tr>
                                    </c:when>
                                    <c:otherwise>
                                        <c:forEach var="r" items="${rentals}">
                                            <tr>
                                                <td>
                                                    <input type="checkbox" class="row-checkbox" name="selectedIds"
                                                        value="${r.id}" data-room-id="${r.idRoom}">
                                                </td>
                                                <td><span class="room-code-badge">PT-${String.format('%03d',
                                                        r.idRoom)}</span></td>
                                                <td>${r.nameRenter}</td>
                                                <td>${r.phone}</td>
                                                <td>${r.dateStart}</td>
                                                <td>${r.paymentMethod}</td>
                                                <td>${r.nameApprover}</td>
                                                <td>${r.note}</td>
                                                <td>
                                                    <a class="btn btn-primary"
                                                        href="${pageContext.request.contextPath}/rentals/edit?id=${r.id}">
                                                        Sửa
                                                    </a>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </c:otherwise>
                                </c:choose>
                            </tbody>
                        </table>
                    </form>
                </div>

                <!-- TAB 3: NHỮNG PHÒNG ĐANG TRỐNG -->
                <div id="tab-available" class="tab-panel">
                    <table>
                        <thead>
                            <tr>
                                <th>ID phòng</th>
                                <th>Mã phòng</th>
                                <th>Trạng thái</th>
                                <th>Thao tác</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:choose>
                                <c:when test="${empty availableRooms}">
                                    <tr>
                                        <td colspan="4" style="text-align: center;">Hiện không có phòng trống.</td>
                                    </tr>
                                </c:when>
                                <c:otherwise>
                                    <c:forEach var="room" items="${availableRooms}">
                                        <tr>
                                            <td>${room.id}</td>
                                            <td><span class="room-code-badge">PT-${String.format('%03d',
                                                    room.id)}</span></td>
                                            <td><span class="status-badge">${room.status}</span></td>
                                            <td>
                                                <a class="btn btn-primary"
                                                    href="${pageContext.request.contextPath}/rentals/create?roomId=${room.id}">
                                                    Cho thuê
                                                </a>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </c:otherwise>
                            </c:choose>
                        </tbody>
                    </table>
                </div>
            </div>

            <!-- MODAL XÁC NHẬN XÓA -->
            <div id="deleteModal" class="modal-backdrop">
                <div class="modal-box">
                    <h3 style="margin-top: 0;">Xác nhận xóa</h3>
                    <p id="deleteModalText">Bạn có chắc chắn muốn xóa các thông tin thuê phòng đã chọn không?</p>
                    <div class="modal-actions">
                        <button type="button" class="btn btn-secondary" onclick="closeDeleteModal()">Hủy</button>
                        <button type="button" class="btn btn-danger" onclick="submitDeleteForm()">Xác nhận xóa</button>
                    </div>
                </div>
            </div>

            <!-- MODAL XÁC NHẬN ĐĂNG XUẤT -->
            <div id="logoutModal" class="modal-backdrop">
                <div class="modal-box">
                    <h3 style="margin-top: 0;">Xác nhận đăng xuất</h3>
                    <p style="margin: 0; color: #475569;">Bạn có chắc chắn muốn đăng xuất khỏi hệ thống không?</p>
                    <div class="modal-actions">
                        <button type="button" class="btn btn-secondary" onclick="closeLogoutModal()">Không</button>
                        <a href="${pageContext.request.contextPath}/logout" class="btn btn-danger">Có, đăng xuất</a>
                    </div>
                </div>
            </div>

            <script>
                function toggleProfileMenu(event) {
                    event.stopPropagation();
                    const wrapper = document.getElementById("profileWrapper");
                    const btn = document.getElementById("profileBtn");
                    const isOpen = wrapper.classList.toggle("open");
                    btn.setAttribute("aria-expanded", isOpen ? "true" : "false");
                }

                document.addEventListener("click", function (event) {
                    const wrapper = document.getElementById("profileWrapper");
                    const btn = document.getElementById("profileBtn");
                    if (wrapper && !wrapper.contains(event.target)) {
                        wrapper.classList.remove("open");
                        if (btn) {
                            btn.setAttribute("aria-expanded", "false");
                        }
                    }
                });

                function switchTab(tabId, btnEl) {
                    document.querySelectorAll('.tab-panel').forEach(p => p.classList.remove('active'));
                    document.querySelectorAll('.tab-btn').forEach(b => b.classList.remove('active'));
                    document.getElementById(tabId).classList.add('active');
                    btnEl.classList.add('active');
                }

                function toggleAll(masterCheckbox) {
                    document.querySelectorAll('.row-checkbox').forEach(cb => cb.checked = masterCheckbox.checked);
                }

                function openDeleteModal() {
                    const checked = Array.from(document.querySelectorAll('.row-checkbox:checked'));
                    if (checked.length === 0) {
                        document.getElementById('deleteModalText').textContent = 'Vui lòng chọn ít nhất một phòng đang thuê để xóa.';
                        document.querySelector('#deleteModal .btn-danger').style.display = 'none';
                    } else {
                        const roomCodes = checked.map(cb => {
                            const rawId = cb.getAttribute('data-room-id');
                            const num = parseInt(rawId, 10);
                            return isNaN(num) ? rawId : 'PT-' + String(num).padStart(3, '0');
                        });
                        document.getElementById('deleteModalText').textContent =
                            'Bạn có muốn xóa thông tin thuê trọ của ' + checked.length + ' phòng ' + roomCodes.join(', ') + ' hay không?';
                        document.querySelector('#deleteModal .btn-danger').style.display = 'inline-block';
                    }
                    document.getElementById('deleteModal').classList.add('show');
                }

                function closeDeleteModal() {
                    document.getElementById('deleteModal').classList.remove('show');
                }

                function submitDeleteForm() {
                    const checked = document.querySelectorAll('.row-checkbox:checked');
                    const container = document.getElementById('hiddenRoomIdsContainer');
                    container.innerHTML = '';
                    checked.forEach(cb => {
                        const input = document.createElement('input');
                        input.type = 'hidden';
                        input.name = 'selectedRoomIds';
                        input.value = cb.getAttribute('data-room-id');
                        container.appendChild(input);
                    });
                    document.getElementById('deleteForm').submit();
                }

                function openLogoutModal() {
                    const wrapper = document.getElementById("profileWrapper");
                    const btn = document.getElementById("profileBtn");
                    if (wrapper) {
                        wrapper.classList.remove("open");
                    }
                    if (btn) {
                        btn.setAttribute("aria-expanded", "false");
                    }
                    document.getElementById("logoutModal").classList.add("show");
                }

                function closeLogoutModal() {
                    document.getElementById("logoutModal").classList.remove("show");
                }

                document.addEventListener("DOMContentLoaded", function () {
                    const params = new URLSearchParams(window.location.search);
                    const hasKeyword = (params.get("keyword") || "").trim() !== "";
                    const msg = params.get("msg");
                    const tab = params.get("tab");

                    if (tab === "available") {
                        const availableBtn = document.querySelector('.tab-btn[data-tab="tab-available"]');
                        if (availableBtn) {
                            switchTab("tab-available", availableBtn);
                        }
                    } else if (tab === "rented" || hasKeyword || msg === "created" || msg === "deleted" || msg === "updated") {
                        const rentedBtn = document.querySelector('.tab-btn[data-tab="tab-rented"]');
                        if (rentedBtn) {
                            switchTab("tab-rented", rentedBtn);
                        }
                    }
                });
            </script>
        </body>

        </html>