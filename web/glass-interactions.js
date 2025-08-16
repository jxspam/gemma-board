// Gemma Board - Enhanced Glass Interactions

// Liquid Card Class for Advanced Interactions
class LiquidCard {
    constructor(element) {
        this.element = element;
        this.bounds = element.getBoundingClientRect();
        this.init();
    }
    
    init() {
        this.element.addEventListener('mousemove', (e) => this.handleMouseMove(e));
        this.element.addEventListener('mouseenter', (e) => this.handleMouseEnter(e));
        this.element.addEventListener('mouseleave', (e) => this.handleMouseLeave(e));
        this.element.addEventListener('click', (e) => this.createRipple(e));
    }
    
    handleMouseMove(e) {
        const rect = this.element.getBoundingClientRect();
        const x = e.clientX - rect.left;
        const y = e.clientY - rect.top;
        
        const centerX = rect.width / 2;
        const centerY = rect.height / 2;
        
        const rotateX = ((y - centerY) / centerY) * 10;
        const rotateY = ((centerX - x) / centerX) * 10;
        
        this.element.style.transform = `
            perspective(1000px) 
            rotateX(${rotateX}deg) 
            rotateY(${rotateY}deg) 
            scale(1.02)
        `;
        
        // Move shine effect
        const shine = this.element.querySelector('.card-shine');
        if (shine) {
            const shineX = (x / rect.width) * 100;
            const shineY = (y / rect.height) * 100;
            shine.style.background = `
                radial-gradient(
                    circle at ${shineX}% ${shineY}%,
                    rgba(255, 255, 255, 0.2) 0%,
                    transparent 50%
                )
            `;
        }
    }
    
    handleMouseEnter(e) {
        this.element.style.transition = 'transform 0.1s ease';
        this.createGlow(e);
    }
    
    handleMouseLeave(e) {
        this.element.style.transform = 'perspective(1000px) rotateX(0) rotateY(0) scale(1)';
        this.element.style.transition = 'transform 0.5s ease';
    }
    
    createRipple(e) {
        const ripple = document.createElement('div');
        ripple.className = 'liquid-ripple';
        
        const rect = this.element.getBoundingClientRect();
        const size = Math.max(rect.width, rect.height);
        const x = e.clientX - rect.left - size / 2;
        const y = e.clientY - rect.top - size / 2;
        
        ripple.style.cssText = `
            position: absolute;
            width: ${size}px;
            height: ${size}px;
            left: ${x}px;
            top: ${y}px;
            border-radius: 50%;
            background: radial-gradient(
                circle,
                rgba(255, 255, 255, 0.3) 0%,
                rgba(255, 255, 255, 0.1) 40%,
                transparent 70%
            );
            transform: scale(0);
            animation: liquid-expand 0.8s ease-out;
            pointer-events: none;
            z-index: 100;
        `;
        
        this.element.appendChild(ripple);
        
        ripple.addEventListener('animationend', () => {
            ripple.remove();
        });
    }
    
    createGlow(e) {
        const glow = document.createElement('div');
        glow.className = 'card-glow';
        
        const rect = this.element.getBoundingClientRect();
        const x = e.clientX - rect.left;
        const y = e.clientY - rect.top;
        
        glow.style.cssText = `
            position: absolute;
            width: 100px;
            height: 100px;
            left: ${x - 50}px;
            top: ${y - 50}px;
            background: radial-gradient(
                circle,
                rgba(16, 185, 129, 0.4) 0%,
                transparent 70%
            );
            border-radius: 50%;
            filter: blur(20px);
            animation: glow-expand 1s ease-out;
            pointer-events: none;
        `;
        
        this.element.appendChild(glow);
        
        setTimeout(() => glow.remove(), 1000);
    }
}

// Initialize Liquid Cards
document.addEventListener('DOMContentLoaded', () => {
    // Apply to all tilt cards
    document.querySelectorAll('[data-tilt]').forEach(card => {
        new LiquidCard(card);
    });
    
    // Add subtle parallax to cards on mouse move from Design v3.0
    document.addEventListener('mousemove', (e) => {
        const cards = document.querySelectorAll('.glass-card, .category-card, .glass-feature-card');
        const x = e.clientX / window.innerWidth - 0.5;
        const y = e.clientY / window.innerHeight - 0.5;
        
        cards.forEach((card, index) => {
            const speed = (index + 1) * 2;
            const translateX = x * speed;
            const translateY = y * speed;
            
            card.style.transform = `
                translateX(${translateX}px) 
                translateY(${translateY}px)
            `;
        });
    });
    
    // Check for reduced motion preference
    const prefersReducedMotion = window.matchMedia('(prefers-reduced-motion: reduce)').matches;
    
    if (prefersReducedMotion) {
        // Disable heavy animations
        document.querySelectorAll('.floating, .gradient-orb').forEach(el => {
            el.style.animation = 'none';
        });
    }
    
    // Smooth scroll with glass blur intensity
    let ticking = false;
    function updateGlassBlur() {
        const scrolled = window.pageYOffset;
        const maxScroll = document.documentElement.scrollHeight - window.innerHeight;
        const scrollPercent = Math.min(scrolled / maxScroll, 1);
        
        // Update navigation blur
        const nav = document.querySelector('.glass-nav');
        if (nav) {
            const blurAmount = 40 + (scrollPercent * 20);
            nav.style.backdropFilter = `blur(${blurAmount}px) saturate(${180 - scrollPercent * 30}%)`;
        }
        
        // Parallax for orbs
        document.querySelectorAll('.gradient-orb').forEach((orb, index) => {
            const speed = (index + 1) * 0.3;
            orb.style.transform = `translateY(${scrolled * speed}px)`;
        });
        
        ticking = false;
    }
    
    window.addEventListener('scroll', () => {
        if (!ticking) {
            requestAnimationFrame(updateGlassBlur);
            ticking = true;
        }
    });
    
    // Interactive gradient follow cursor
    let mouseX = 0;
    let mouseY = 0;
    let currentX = 0;
    let currentY = 0;
    const speed = 0.05;
    
    document.addEventListener('mousemove', (e) => {
        mouseX = e.clientX / window.innerWidth;
        mouseY = e.clientY / window.innerHeight;
    });
    
    function animateOrbs() {
        currentX += (mouseX - currentX) * speed;
        currentY += (mouseY - currentY) * speed;
        
        document.querySelectorAll('.gradient-orb').forEach((orb, index) => {
            const moveSpeed = (index + 1) * 50;
            orb.style.transform = `translate(${currentX * moveSpeed}px, ${currentY * moveSpeed}px)`;
        });
        
        requestAnimationFrame(animateOrbs);
    }
    animateOrbs();
    
    // Button interactions
    document.querySelectorAll('.glass-button').forEach(button => {
        button.addEventListener('click', function(e) {
            // Create ripple effect
            const rect = this.getBoundingClientRect();
            const x = e.clientX - rect.left;
            const y = e.clientY - rect.top;
            
            const ripple = document.createElement('span');
            ripple.className = 'button-ripple';
            ripple.style.cssText = `
                position: absolute;
                left: ${x}px;
                top: ${y}px;
                width: 0;
                height: 0;
                border-radius: 50%;
                background: rgba(255, 255, 255, 0.5);
                transform: translate(-50%, -50%);
                animation: button-ripple 0.6s ease-out;
                pointer-events: none;
            `;
            
            this.appendChild(ripple);
            
            setTimeout(() => ripple.remove(), 600);
            
            // Handle download button
            if (this.textContent.includes('Download APK')) {
                createDownloadAnimation();
            }
        });
        
        // Magnetic effect on hover
        button.addEventListener('mousemove', function(e) {
            const rect = this.getBoundingClientRect();
            const x = e.clientX - rect.left - rect.width / 2;
            const y = e.clientY - rect.top - rect.height / 2;
            
            this.style.transform = `translate(${x * 0.1}px, ${y * 0.1}px)`;
        });
        
        button.addEventListener('mouseleave', function() {
            this.style.transform = 'translate(0, 0)';
        });
    });
    
    // Create download animation
    function createDownloadAnimation() {
        const notification = document.createElement('div');
        notification.className = 'download-notification';
        notification.innerHTML = `
            <div class="notification-content">
                <span class="notification-icon">💎</span>
                <span class="notification-text">Preparing Gemma Board APK...</span>
            </div>
        `;
        notification.style.cssText = `
            position: fixed;
            top: 100px;
            right: 20px;
            background: rgba(255, 255, 255, 0.1);
            backdrop-filter: blur(20px);
            border: 1px solid rgba(255, 255, 255, 0.2);
            border-radius: 20px;
            padding: 20px 30px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.2);
            z-index: 10000;
            animation: slide-in 0.5s ease-out;
            color: white;
        `;
        
        document.body.appendChild(notification);
        
        setTimeout(() => {
            notification.style.animation = 'slide-out 0.5s ease-out';
            setTimeout(() => notification.remove(), 500);
        }, 3000);
    }
    
    // Smooth anchor scrolling
    document.querySelectorAll('a[href^="#"]').forEach(anchor => {
        anchor.addEventListener('click', function(e) {
            e.preventDefault();
            const target = document.querySelector(this.getAttribute('href'));
            if (target) {
                target.scrollIntoView({
                    behavior: 'smooth',
                    block: 'start'
                });
            }
        });
    });
    
    // Intersection Observer for fade-in animations
    const observerOptions = {
        threshold: 0.1,
        rootMargin: '0px 0px -50px 0px'
    };
    
    const observer = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                entry.target.classList.add('visible');
                entry.target.style.animation = 'fade-in-up 0.8s ease-out';
            }
        });
    }, observerOptions);
    
    document.querySelectorAll('.glass-feature-card, .category-card, .use-case-card').forEach(card => {
        observer.observe(card);
    });
    
    // Add CSS animations
    const style = document.createElement('style');
    style.textContent = `
        @keyframes liquid-expand {
            to {
                transform: scale(4);
                opacity: 0;
            }
        }
        
        @keyframes glow-expand {
            to {
                transform: scale(3);
                opacity: 0;
            }
        }
        
        @keyframes button-ripple {
            to {
                width: 300px;
                height: 300px;
                opacity: 0;
            }
        }
        
        @keyframes slide-in {
            from {
                transform: translateX(100%);
                opacity: 0;
            }
            to {
                transform: translateX(0);
                opacity: 1;
            }
        }
        
        @keyframes slide-out {
            from {
                transform: translateX(0);
                opacity: 1;
            }
            to {
                transform: translateX(100%);
                opacity: 0;
            }
        }
        
        @keyframes fade-in-up {
            from {
                opacity: 0;
                transform: translateY(30px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }
        
        .notification-content {
            display: flex;
            align-items: center;
            gap: 15px;
        }
        
        .notification-icon {
            font-size: 1.5rem;
            animation: sparkle 1s infinite;
        }
    `;
    document.head.appendChild(style);
    
    // Version badge animation
    const versionBadge = document.querySelector('.version-badge');
    if (versionBadge) {
        setInterval(() => {
            versionBadge.style.animation = 'pulse 1s ease-out';
            setTimeout(() => {
                versionBadge.style.animation = '';
            }, 1000);
        }, 5000);
    }
    
    // Add pulse animation
    const pulseStyle = document.createElement('style');
    pulseStyle.textContent = `
        @keyframes pulse {
            0%, 100% {
                transform: scale(1);
            }
            50% {
                transform: scale(1.05);
            }
        }
    `;
    document.head.appendChild(pulseStyle);
});

// Performance monitoring
if ('performance' in window) {
    window.addEventListener('load', () => {
        const perfData = window.performance.timing;
        const pageLoadTime = perfData.loadEventEnd - perfData.navigationStart;
        console.log(`🚀 Gemma Board loaded in ${pageLoadTime}ms`);
    });
}

// Service Worker Registration (for PWA capabilities)
if ('serviceWorker' in navigator) {
    window.addEventListener('load', () => {
        navigator.serviceWorker.register('/sw.js').then(
            registration => console.log('ServiceWorker registered'),
            err => console.log('ServiceWorker registration failed')
        );
    });
}