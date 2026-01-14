// 模拟推荐算法：基于用户兴趣标签推荐（前端简易版）
function getRecommendVideoList(userId) {
    // 模拟用户兴趣标签（后续从后端获取）
    const userTags = ['前端开发', '算法', '游戏'];
    // 模拟视频标签库
    const videoTags = {
        1: ['前端开发', '编程'],
        2: ['算法', '推荐系统'],
        3: ['游戏', '第五人格'],
        4: ['美食', '探店'],
        5: ['旅游', 'vlog']
    };

    // 计算标签匹配度，返回匹配度高的视频
    return mockVideoList.filter(video => {
        const tags = videoTags[video.id] || [];
        return tags.some(tag => userTags.includes(tag));
    });
}

// 页面初始化时调用推荐算法（模拟）
$(function() {
    // 假设用户ID为1（后续从登录态获取）
    const recommendList = getRecommendVideoList(1);
    console.log('推荐视频列表：', recommendList);
});
