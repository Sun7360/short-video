// 模拟推荐视频数据（后续替换为接口返回数据）
mockVideoList = [
    { id: 1, title: '零基础学前端开发', cover: 'assets/images/default-cover.jpg', author: '编程小课堂', playCount: 12000, likeCount: 3500 ,videoUrl:'../assets/videos/test.mp4'},
    { id: 2, title: '短视频推荐算法原理', cover: 'assets/images/default-cover.jpg', author: '算法研究员', playCount: 8900, likeCount: 2800 ,videoUrl:'../assets/videos/test2.mp4'},
    { id: 3, title: '第五人格新角色玩法', cover: 'assets/images/default-cover.jpg', author: '游戏解说员', playCount: 25000, likeCount: 6200 ,videoUrl:'../assets/videos/test3.mp4'}
];

// 初始化视频列表
function initVideoList() {
    const container = $('#videoListContainer');
    container.empty(); // 清空容器

    // 遍历视频数据渲染卡片
    mockVideoList.forEach(video => {
        const videoCard = `
            <div class="card video-card" data-video-id="${video.id}">
                <img src="${video.cover}" alt="${video.title}">
                <div class="card-body">
                    <h5 class="card-title">${video.title}</h5>
                    <p class="card-text">UP主：${video.author}</p>
                    <div class="video-info">
                        <span>播放：${video.playCount}</span>
                        <span class="like-btn" data-video-id="${video.id}">点赞(${video.likeCount})</span>
                        <a href="pages/video-play.html?id=${video.id}" class="btn btn-sm btn-primary">播放</a>
                    </div>
                </div>
            </div>
        `;
        container.append(videoCard);
    });
}
