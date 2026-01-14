// 监听点赞按钮点击事件
$(document).on('click', '.like-btn', function() {
    const videoId = $(this).data('video-id');
    const $this = $(this);

    // 模拟点赞接口请求
    request(`/video/like/${videoId}`, 'POST')
        .then(res => {
            // 解析当前点赞数并+1
            const currentLike = parseInt($this.text().match(/\d+/)[0]);
            $this.text(`点赞(${currentLike + 1})`);
            alert('点赞成功！');
        })
        .catch(err => {
            alert('点赞失败，请重试！');
            console.error('点赞接口错误：', err);
        });
});

// 监听视频播放埋点（页面跳转时触发）
$(document).on('click', 'a[href*="video-play.html"]', function() {
    const videoId = $(this).closest('.video-card').data('video-id');
    // 模拟播放埋点接口请求
    request(`/video/play/${videoId}`, 'POST')
        .catch(err => console.error('播放埋点错误：', err));
});