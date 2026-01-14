// 侧边栏切换功能
$(document).ready(function() {
    // 侧边栏折叠按钮事件
    $('#sidebarCollapse').on('click', function() {
        $('#sidebar').toggleClass('active');
        $('#content').toggleClass('active');
    });
});

// 表单验证工具类
class FormValidator {
    constructor(form) {
        this.form = form;
        this.errors = [];
    }
    
    // 验证必填字段
    validateRequired(fields) {
        fields.forEach(field => {
            const element = document.querySelector(field);
            if (element && !element.value.trim()) {
                this.errors.push(`${element.labels[0]?.textContent || field} 不能为空`);
                element.classList.add('is-invalid');
            } else if (element) {
                element.classList.remove('is-invalid');
            }
        });
        return this.errors.length === 0;
    }
    
    // 验证邮箱格式
    validateEmail(field) {
        const element = document.querySelector(field);
        const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
        
        if (element && element.value.trim() && !emailRegex.test(element.value.trim())) {
            this.errors.push('请输入有效的邮箱地址');
            element.classList.add('is-invalid');
            return false;
        } else if (element) {
            element.classList.remove('is-invalid');
        }
        return true;
    }
    
    // 验证手机号码格式
    validatePhone(field) {
        const element = document.querySelector(field);
        const phoneRegex = /^1[3-9]\d{9}$/;
        
        if (element && element.value.trim() && !phoneRegex.test(element.value.trim())) {
            this.errors.push('请输入有效的手机号码');
            element.classList.add('is-invalid');
            return false;
        } else if (element) {
            element.classList.remove('is-invalid');
        }
        return true;
    }
    
    // 验证密码强度
    validatePassword(field) {
        const element = document.querySelector(field);
        const password = element?.value.trim();
        
        if (element && password) {
            if (password.length < 6) {
                this.errors.push('密码长度不能少于6位');
                element.classList.add('is-invalid');
                return false;
            } else {
                element.classList.remove('is-invalid');
            }
        }
        return true;
    }
    
    // 验证两次密码是否一致
    validatePasswordMatch(passwordField, confirmField) {
        const password = document.querySelector(passwordField)?.value;
        const confirm = document.querySelector(confirmField)?.value;
        
        if (password && confirm && password !== confirm) {
            this.errors.push('两次输入的密码不一致');
            document.querySelector(confirmField)?.classList.add('is-invalid');
            return false;
        } else if (document.querySelector(confirmField)) {
            document.querySelector(confirmField).classList.remove('is-invalid');
        }
        return true;
    }
    
    // 获取错误信息
    getErrors() {
        return this.errors;
    }
    
    // 清空错误信息
    clearErrors() {
        this.errors = [];
        this.form.querySelectorAll('.is-invalid').forEach(field => {
            field.classList.remove('is-invalid');
        });
    }
}

// 模态框管理工具
class ModalManager {
    constructor() {
        this.modals = document.querySelectorAll('.modal');
    }
    
    // 显示模态框
    showModal(modalId) {
        const modal = new bootstrap.Modal(document.getElementById(modalId));
        modal.show();
    }
    
    // 隐藏模态框
    hideModal(modalId) {
        const modal = bootstrap.Modal.getInstance(document.getElementById(modalId));
        if (modal) {
            modal.hide();
        }
    }
    
    // 隐藏所有模态框
    hideAllModals() {
        bootstrap.Modal.getInstance(document.querySelector('.modal.show'))?.hide();
    }
    
    // 设置模态框内容
    setModalContent(modalId, content) {
        const modalBody = document.getElementById(modalId)?.querySelector('.modal-body');
        if (modalBody) {
            modalBody.innerHTML = content;
        }
    }
    
    // 设置模态框标题
    setModalTitle(modalId, title) {
        const modalTitle = document.getElementById(modalId)?.querySelector('.modal-title');
        if (modalTitle) {
            modalTitle.textContent = title;
        }
    }
}

// 表格操作工具
class TableManager {
    constructor(tableElement) {
        this.table = document.querySelector(tableElement);
        this.tableBody = this.table?.querySelector('tbody');
    }
    
    // 搜索功能
    search(searchTerm, searchColumns = []) {
        if (!this.tableBody) return;
        
        const rows = this.tableBody.querySelectorAll('tr');
        
        rows.forEach(row => {
            const cells = row.querySelectorAll('td');
            let found = false;
            
            cells.forEach((cell, index) => {
                if (searchColumns.length === 0 || searchColumns.includes(index)) {
                    if (cell.textContent.toLowerCase().includes(searchTerm.toLowerCase())) {
                        found = true;
                    }
                }
            });
            
            row.style.display = found ? '' : 'none';
        });
    }
    
    // 筛选功能
    filter(columnIndex, filterValue) {
        if (!this.tableBody) return;
        
        const rows = this.tableBody.querySelectorAll('tr');
        
        rows.forEach(row => {
            const cell = row.querySelectorAll('td')[columnIndex];
            if (cell) {
                const display = filterValue === '' || cell.textContent === filterValue;
                row.style.display = display ? '' : 'none';
            }
        });
    }
    
    // 排序功能
    sort(columnIndex, order = 'asc') {
        if (!this.tableBody) return;
        
        const rows = Array.from(this.tableBody.querySelectorAll('tr'));
        
        rows.sort((a, b) => {
            const aVal = a.querySelectorAll('td')[columnIndex].textContent;
            const bVal = b.querySelectorAll('td')[columnIndex].textContent;
            
            // 判断是否为数字
            if (!isNaN(aVal) && !isNaN(bVal)) {
                return order === 'asc' ? Number(aVal) - Number(bVal) : Number(bVal) - Number(aVal);
            } else {
                return order === 'asc' ? 
                    aVal.localeCompare(bVal) : 
                    bVal.localeCompare(aVal);
            }
        });
        
        // 重新插入排序后的行
        rows.forEach(row => this.tableBody.appendChild(row));
    }
    
    // 获取选中行
    getSelectedRows() {
        if (!this.tableBody) return [];
        return Array.from(this.tableBody.querySelectorAll('tr.selected'));
    }
    
    // 清空选中行
    clearSelectedRows() {
        if (!this.tableBody) return;
        this.tableBody.querySelectorAll('tr.selected').forEach(row => {
            row.classList.remove('selected');
        });
    }
}

// 通知消息工具
class Notification {
    static show(message, type = 'success', duration = 3000) {
        // 创建通知元素
        const notification = document.createElement('div');
        notification.className = `alert alert-${type} notification fixed-top end-0 m-3`;
        notification.style.zIndex = '9999';
        notification.innerHTML = `
            <div class="d-flex justify-content-between align-items-center">
                <span>${message}</span>
                <button type="button" class="btn-close" onclick="this.parentElement.parentElement.remove()"></button>
            </div>
        `;
        
        // 添加到页面
        document.body.appendChild(notification);
        
        // 自动移除
        setTimeout(() => {
            if (notification.parentNode) {
                notification.parentNode.removeChild(notification);
            }
        }, duration);
    }
    
    static success(message, duration = 3000) {
        this.show(message, 'success', duration);
    }
    
    static error(message, duration = 5000) {
        this.show(message, 'danger', duration);
    }
    
    static warning(message, duration = 4000) {
        this.show(message, 'warning', duration);
    }
    
    static info(message, duration = 3000) {
        this.show(message, 'info', duration);
    }
}

// 工具函数集合
class Utils {
    // 格式化日期
    static formatDate(date, format = 'YYYY-MM-DD') {
        const d = new Date(date);
        const year = d.getFullYear();
        const month = String(d.getMonth() + 1).padStart(2, '0');
        const day = String(d.getDate()).padStart(2, '0');
        const hours = String(d.getHours()).padStart(2, '0');
        const minutes = String(d.getMinutes()).padStart(2, '0');
        const seconds = String(d.getSeconds()).padStart(2, '0');
        
        return format
            .replace('YYYY', year)
            .replace('MM', month)
            .replace('DD', day)
            .replace('HH', hours)
            .replace('mm', minutes)
            .replace('ss', seconds);
    }
    
    // 格式化数字（添加千位分隔符）
    static formatNumber(num) {
        return num.toString().replace(/\B(?=(\d{3})+(?!\d))/g, ',');
    }
    
    // 获取随机颜色
    static getRandomColor() {
        const letters = '0123456789ABCDEF';
        let color = '#';
        for (let i = 0; i < 6; i++) {
            color += letters[Math.floor(Math.random() * 16)];
        }
        return color;
    }
    
    // 深拷贝对象
    static deepCopy(obj) {
        return JSON.parse(JSON.stringify(obj));
    }
    
    // 防抖函数
    static debounce(func, wait) {
        let timeout;
        return function executedFunction(...args) {
            const later = () => {
                clearTimeout(timeout);
                func(...args);
            };
            clearTimeout(timeout);
            timeout = setTimeout(later, wait);
        };
    }
    
    // 节流函数
    static throttle(func, limit) {
        let inThrottle;
        return function() {
            const args = arguments;
            const context = this;
            if (!inThrottle) {
                func.apply(context, args);
                inThrottle = true;
                setTimeout(() => inThrottle = false, limit);
            }
        };
    }
    
    // 滚动到指定元素
    static scrollToElement(element, offset = 0) {
        const elementTop = element.getBoundingClientRect().top + window.pageYOffset;
        window.scrollTo({
            top: elementTop - offset,
            behavior: 'smooth'
        });
    }
}

// 数据模拟工具
class MockData {
    // 生成随机用户数据
    static generateUsers(count = 10) {
        const users = [];
        const names = ['张三', '李四', '王五', '赵六', '孙七', '周八', '吴九', '郑十', '钱一', '孙二'];
        const departments = ['技术部', '市场部', '财务部', '人力资源部', '销售部'];
        
        for (let i = 1; i <= count; i++) {
            users.push({
                id: i,
                username: `user${i}`,
                name: names[Math.floor(Math.random() * names.length)],
                email: `user${i}@example.com`,
                phone: `13800138${String(i).padStart(4, '0')}`,
                department: departments[Math.floor(Math.random() * departments.length)],
                position: Math.random() > 0.5 ? '经理' : '员工',
                status: Math.random() > 0.2 ? '在职' : '离职',
                joinDate: Utils.formatDate(new Date(Date.now() - Math.random() * 365 * 24 * 60 * 60 * 1000))
            });
        }
        
        return users;
    }
    
    // 生成随机学生数据
    static generateStudents(count = 10) {
        const students = [];
        const names = ['张三', '李四', '王五', '赵六', '孙七', '周八', '吴九', '郑十', '钱一', '孙二'];
        const classes = ['软件工程1班', '软件工程2班', '计算机科学与技术1班', '计算机科学与技术2班', '网络工程1班'];
        const majors = ['软件工程', '计算机科学与技术', '网络工程', '信息安全', '人工智能'];
        const colleges = ['计算机学院', '信息工程学院', '软件学院'];
        
        for (let i = 1; i <= count; i++) {
            students.push({
                id: i,
                studentId: `2021${String(i).padStart(4, '0')}`,
                name: names[Math.floor(Math.random() * names.length)],
                gender: Math.random() > 0.5 ? '男' : '女',
                age: 18 + Math.floor(Math.random() * 5),
                className: classes[Math.floor(Math.random() * classes.length)],
                major: majors[Math.floor(Math.random() * majors.length)],
                college: colleges[Math.floor(Math.random() * colleges.length)],
                phone: `13800138${String(i).padStart(4, '0')}`,
                enrollmentDate: Utils.formatDate(new Date(Date.now() - Math.random() * 2 * 365 * 24 * 60 * 60 * 1000)),
                status: Math.random() > 0.1 ? '在读' : Math.random() > 0.5 ? '休学' : '毕业'
            });
        }
        
        return students;
    }
    
    // 生成随机部门数据
    static generateDepartments(count = 5) {
        const departments = [];
        const names = ['技术部', '市场部', '财务部', '人力资源部', '销售部', '研发部', '客服部', '行政部'];
        
        for (let i = 1; i <= count; i++) {
            departments.push({
                id: i,
                name: names[Math.floor(Math.random() * names.length)],
                description: `${names[Math.floor(Math.random() * names.length)]}负责公司的相关业务`,
                parentId: Math.random() > 0.5 ? Math.floor(Math.random() * (i - 1)) + 1 : null,
                employeeCount: Math.floor(Math.random() * 50) + 5
            });
        }
        
        return departments;
    }
    
    // 生成统计数据
    static generateStatistics() {
        return {
            totalUsers: 125,
            totalStudents: 5876,
            totalDepartments: 23,
            totalProjects: 45,
            userGrowth: [28, 35, 42, 50, 65, 80, 100, 115, 125],
            departmentDistribution: {
                '技术部': 45,
                '市场部': 20,
                '财务部': 15,
                '人力资源部': 12,
                '销售部': 28
            },
            studentStatus: {
                '在读': 5230,
                '休学': 210,
                '毕业': 436
            }
        };
    }
}

// 图表工具（简易版）
class ChartUtils {
    // 创建简单柱状图
    static createBarChart(container, data, labels) {
        const canvas = document.createElement('canvas');
        container.innerHTML = '';
        container.appendChild(canvas);
        
        const ctx = canvas.getContext('2d');
        const width = canvas.width = container.clientWidth;
        const height = canvas.height = 300;
        
        const barWidth = (width - 40) / data.length;
        const maxValue = Math.max(...data);
        
        // 绘制柱状图
        data.forEach((value, index) => {
            const barHeight = (value / maxValue) * (height - 80);
            const x = 20 + index * barWidth + 10;
            const y = height - 40 - barHeight;
            
            // 绘制柱子
            ctx.fillStyle = '#0d6efd';
            ctx.fillRect(x, y, barWidth - 20, barHeight);
            
            // 绘制标签
            ctx.fillStyle = '#333';
            ctx.font = '12px Arial';
            ctx.textAlign = 'center';
            ctx.fillText(labels[index], x + (barWidth - 20) / 2, height - 15);
            
            // 绘制数值
            ctx.fillText(value, x + (barWidth - 20) / 2, y - 10);
        });
    }
    
    // 创建简单饼图
    static createPieChart(container, data, labels) {
        const canvas = document.createElement('canvas');
        container.innerHTML = '';
        container.appendChild(canvas);
        
        const ctx = canvas.getContext('2d');
        const width = canvas.width = container.clientWidth;
        const height = canvas.height = 300;
        
        const centerX = width / 2;
        const centerY = height / 2;
        const radius = Math.min(centerX, centerY) - 20;
        
        const total = data.reduce((sum, value) => sum + value, 0);
        let startAngle = 0;
        
        // 绘制饼图
        data.forEach((value, index) => {
            const sliceAngle = (value / total) * 2 * Math.PI;
            
            // 绘制扇形
            ctx.beginPath();
            ctx.moveTo(centerX, centerY);
            ctx.arc(centerX, centerY, radius, startAngle, startAngle + sliceAngle);
            ctx.closePath();
            
            ctx.fillStyle = Utils.getRandomColor();
            ctx.fill();
            ctx.strokeStyle = '#fff';
            ctx.lineWidth = 2;
            ctx.stroke();
            
            // 绘制标签
            const labelAngle = startAngle + sliceAngle / 2;
            const labelX = centerX + Math.cos(labelAngle) * (radius + 20);
            const labelY = centerY + Math.sin(labelAngle) * (radius + 20);
            
            ctx.fillStyle = '#333';
            ctx.font = '12px Arial';
            ctx.textAlign = 'center';
            ctx.fillText(`${labels[index]}: ${value}`, labelX, labelY);
            
            startAngle += sliceAngle;
        });
    }
}

// 初始化管理系统公共功能
function initAdminSystem() {
    // 初始化模态框管理器
    window.modalManager = new ModalManager();
    
    // 初始化表单验证
    document.querySelectorAll('form').forEach(form => {
        form.addEventListener('submit', function(e) {
            const validator = new FormValidator(this);
            // 可以在这里添加默认的表单验证规则
        });
    });
    
    // 为所有表格添加排序功能
    document.querySelectorAll('table th').forEach((header, index) => {
        header.style.cursor = 'pointer';
        header.dataset.order = 'asc';
        
        header.addEventListener('click', function() {
            const table = this.closest('table');
            const tableManager = new TableManager(table);
            
            // 切换排序顺序
            this.dataset.order = this.dataset.order === 'asc' ? 'desc' : 'asc';
            
            // 更新排序指示器
            table.querySelectorAll('th').forEach(th => {
                th.innerHTML = th.innerHTML.replace(' ↑', '').replace(' ↓', '');
            });
            this.innerHTML += this.dataset.order === 'asc' ? ' ↑' : ' ↓';
            
            // 执行排序
            tableManager.sort(index, this.dataset.order);
        });
    });
    
    // 为所有搜索框添加防抖功能
    document.querySelectorAll('.search-input').forEach(input => {
        input.addEventListener('input', Utils.debounce(function(e) {
            const table = document.querySelector(this.dataset.table);
            if (table) {
                const tableManager = new TableManager(table);
                tableManager.search(this.value);
            }
        }, 300));
    });
}

// 页面加载完成后初始化
document.addEventListener('DOMContentLoaded', function() {
    initAdminSystem();
    
    // 页面特定的初始化代码可以在这里添加
    console.log('管理系统初始化完成');
});

// 全局错误处理
window.addEventListener('error', function(e) {
    console.error('全局错误:', e.error);
    Notification.error('系统发生错误，请刷新页面重试');
});

// 全局Promise错误处理
window.addEventListener('unhandledrejection', function(e) {
    console.error('未处理的Promise错误:', e.reason);
    Notification.error('系统发生错误，请刷新页面重试');
});

// 导出到全局命名空间
window.FormValidator = FormValidator;
window.ModalManager = ModalManager;
window.TableManager = TableManager;
window.Notification = Notification;
window.Utils = Utils;
window.MockData = MockData;
window.ChartUtils = ChartUtils;