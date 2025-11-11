       document.addEventListener('DOMContentLoaded', function() {
            const authModal = document.getElementById('auth-modal');
            const mainContent = document.getElementById('main-content');
            const loginForm = document.getElementById('login-form');
            const registerForm = document.getElementById('register-form');
            const authTabs = document.querySelectorAll('.auth-tab');
            const switchToLogin = document.getElementById('switch-to-login');
            const demoLogin = document.getElementById('demo-login');
            const logoutBtn = document.getElementById('logout-btn');
            
            const avatarModal = document.getElementById('avatar-modal');
            const changeAvatarBtn = document.getElementById('change-avatar-btn');
            const uploadAvatarBtn = document.getElementById('upload-avatar-btn');
            const removeAvatarBtn = document.getElementById('remove-avatar-btn');
            const closeModal = document.querySelector('.close-modal');
            const cancelAvatarBtn = document.getElementById('cancel-avatar-btn');
            const browseBtn = document.getElementById('browse-btn');
            const avatarFile = document.getElementById('avatar-file');
            const saveAvatarBtn = document.getElementById('save-avatar-btn');
            const previewImage = document.getElementById('preview-image');
            const avatarImg = document.getElementById('avatar-img');
            const fileDropArea = document.getElementById('file-drop-area');
            const profileForm = document.getElementById('profile-form');
            const saveNotification = document.getElementById('save-notification');
            const userName = document.getElementById('user-name');
            const userEmail = document.getElementById('user-email');
            
            const themeSwitcher = document.getElementById('theme-switcher');
            const themeIcon = document.getElementById('theme-icon');
            const themeText = document.getElementById('theme-text');
            const htmlElement = document.documentElement;
            
            const isLoggedIn = localStorage.getItem('isLoggedIn') === 'true';
            const userData = JSON.parse(localStorage.getItem('userData') || '{}');
            
            if (isLoggedIn && userData.email) {
                showMainContent(userData);
            } else {
                authModal.style.display = 'flex';
            }
            
            authTabs.forEach(tab => {
                tab.addEventListener('click', function() {
                    const tabName = this.getAttribute('data-tab');
                    
                    authTabs.forEach(t => t.classList.remove('active'));
                    this.classList.add('active');
                    
                    document.querySelectorAll('.auth-form').forEach(form => {
                        form.classList.remove('active');
                    });
                    document.getElementById(`${tabName}-form`).classList.add('active');
                });
            });
            
            switchToLogin.addEventListener('click', function() {
                authTabs.forEach(t => t.classList.remove('active'));
                document.querySelector('[data-tab="login"]').classList.add('active');
                
                document.querySelectorAll('.auth-form').forEach(form => {
                    form.classList.remove('active');
                });
                loginForm.classList.add('active');
            });
            

            loginForm.addEventListener('submit', function(e) {
                e.preventDefault();
                
                const email = document.getElementById('login-email').value;
                const password = document.getElementById('login-password').value;
                

                if (email && password) {
                    const userData = {
                        email: email,
                        name: email.split('@')[0] 
                    };
                    
                    localStorage.setItem('isLoggedIn', 'true');
                    localStorage.setItem('userData', JSON.stringify(userData));
                    
                    showMainContent(userData);
                }
            });
            

            registerForm.addEventListener('submit', function(e) {
                e.preventDefault();
                
                const email = document.getElementById('register-email').value;
                const password = document.getElementById('register-password').value;
                const confirmPassword = document.getElementById('register-confirm-password').value;
                
                if (password !== confirmPassword) {
                    alert('Пароли не совпадают!');
                    return;
                }
                
                
                if (email && password) {
                    const userData = {
                        email: email,
                        name: email.split('@')[0] 
                    };
                    
                    localStorage.setItem('isLoggedIn', 'true');
                    localStorage.setItem('userData', JSON.stringify(userData));
                    
                    showMainContent(userData);
                }
            });
            

            demoLogin.addEventListener('click', function() {
                const userData = {
                    email: 'demo@example.com',
                    name: 'Демо Пользователь'
                };
                
                localStorage.setItem('isLoggedIn', 'true');
                localStorage.setItem('userData', JSON.stringify(userData));
                
                showMainContent(userData);
            });
            

            logoutBtn.addEventListener('click', function() {
                localStorage.removeItem('isLoggedIn');
                localStorage.removeItem('userData');
                
                authModal.style.display = 'flex';
                mainContent.classList.remove('active');
                

                loginForm.reset();
                registerForm.reset();
            });
            
            function showMainContent(userData) {
                authModal.style.display = 'none';
                mainContent.classList.add('active');
                

                userEmail.textContent = userData.email;
                userName.textContent = userData.name;
                document.getElementById('email').value = userData.email;
                document.getElementById('first-name').value = userData.name;
            }
            

            const currentTheme = localStorage.getItem('theme') || 'light';
            setTheme(currentTheme);
            

            themeSwitcher.addEventListener('click', function() {
                const newTheme = htmlElement.getAttribute('data-theme') === 'light' ? 'dark' : 'light';
                setTheme(newTheme);
                localStorage.setItem('theme', newTheme);
            });
            
            function setTheme(theme) {
                htmlElement.setAttribute('data-theme', theme);
                
                if (theme === 'dark') {
                    themeIcon.className = 'fas fa-sun theme-icon';
                    themeText.textContent = 'Светлая тема';
                } else {
                    themeIcon.className = 'fas fa-moon theme-icon';
                    themeText.textContent = 'Тёмная тема';
                }
                

                document.body.classList.add('theme-transition');
                setTimeout(() => {
                    document.body.classList.remove('theme-transition');
                }, 300);
            }
            

            
            changeAvatarBtn.addEventListener('click', openAvatarModal);
            uploadAvatarBtn.addEventListener('click', openAvatarModal);
            
            function openAvatarModal() {
                avatarModal.style.display = 'flex';
                previewImage.style.display = 'none';
                saveAvatarBtn.disabled = true;
            }
            

            closeModal.addEventListener('click', closeAvatarModal);
            cancelAvatarBtn.addEventListener('click', closeAvatarModal);
            
            function closeAvatarModal() {
                avatarModal.style.display = 'none';
            }
            

            browseBtn.addEventListener('click', function() {
                avatarFile.click();
            });
            

            avatarFile.addEventListener('change', function(e) {
                if (e.target.files.length > 0) {
                    const file = e.target.files[0];
                    handleFileSelection(file);
                }
            });
            

            fileDropArea.addEventListener('dragover', function(e) {
                e.preventDefault();
                fileDropArea.style.borderColor = 'var(--primary)';
                fileDropArea.style.backgroundColor = 'rgba(67, 97, 238, 0.05)';
            });
            
            fileDropArea.addEventListener('dragleave', function() {
                fileDropArea.style.borderColor = 'var(--border-color)';
                fileDropArea.style.backgroundColor = 'var(--bg-card)';
            });
            
            fileDropArea.addEventListener('drop', function(e) {
                e.preventDefault();
                fileDropArea.style.borderColor = 'var(--border-color)';
                fileDropArea.style.backgroundColor = 'var(--bg-card)';
                
                if (e.dataTransfer.files.length > 0) {
                    const file = e.dataTransfer.files[0];
                    handleFileSelection(file);
                }
            });
            
            
            function handleFileSelection(file) {

                if (!file.type.match('image.*')) {
                    alert('Пожалуйста, выберите файл изображения (JPG, PNG, GIF)');
                    return;
                }
                
                
                if (file.size > 5 * 1024 * 1024) {
                    alert('Файл слишком большой. Максимальный размер: 5MB');
                    return;
                }
                
                const reader = new FileReader();
                reader.onload = function(e) {
                    previewImage.src = e.target.result;
                    previewImage.style.display = 'block';
                    saveAvatarBtn.disabled = false;
                };
                reader.readAsDataURL(file);
            }
            
            saveAvatarBtn.addEventListener('click', function() {
                avatarImg.src = previewImage.src;
                closeAvatarModal();
                
                console.log('Аватарка сохранена');
            });
            
            removeAvatarBtn.addEventListener('click', function() {
                avatarImg.src = 'https://via.placeholder.com/150/4361ee/ffffff?text=AVATAR';
                
                console.log('Аватарка удалена');
            });
            
            profileForm.addEventListener('submit', function(e) {
                e.preventDefault();
                
                const formData = {
                    firstName: document.getElementById('first-name').value,
                    lastName: document.getElementById('last-name').value,
                    email: document.getElementById('email').value,
                    phone: document.getElementById('phone').value,
                    birthdate: document.getElementById('birthdate').value,
                    gender: document.querySelector('input[name="gender"]:checked').value
                };
                
                userName.textContent = `${formData.firstName} ${formData.lastName}`;
                userEmail.textContent = formData.email;
                
                saveNotification.style.display = 'block';
                
                setTimeout(function() {
                    saveNotification.style.display = 'none';
                }, 3000);
                
                console.log('Данные профиля сохранены:', formData);
            });
        });