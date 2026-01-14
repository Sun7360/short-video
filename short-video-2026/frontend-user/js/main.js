// 公共接口地址（模拟，后续替换为真实后端接口）
const BASE_API = "http://localhost:8080/api";

// 公共工具函数：发起AJAX请求
function request(url, method = "GET", data = {}) {
    return new Promise((resolve, reject) => {
        $.ajax({
            url: BASE_API + url,
            method: method,
            data: data,
            dataType: "json",
            success: (res) => resolve(res),
            error: (err) => reject(err)
        });
    });
}

// 公共工具函数：获取URL参数
function getUrlParam(name) {
    const reg = new RegExp(`(^|&)${name}=([^&]*)(&|$)`);
    const r = window.location.search.substr(1).match(reg);
    return r ? decodeURIComponent(r[2]) : null;
}

// 初始化热度榜图表
function initHotRankChart() {
    const chartDom = document.getElementById('hotRankChart');
    const myChart = echarts.init(chartDom);
    const option = {
        title: { text: '视频热度TOP10' },
        xAxis: { type: 'value', name: '热度值' },
        yAxis: { type: 'category', data: ['视频1', '视频2', '视频3', '视频4', '视频5', '视频6', '视频7', '视频8', '视频9', '视频10'] },
        series: [{ type: 'bar', data: [890, 780, 650, 590, 480, 420, 360, 300, 250, 200] }]
    };
    myChart.setOption(option);
}
