import streamlit as st

st.set_page_config(
    page_title="Ex-stream-ly Cool App",
    page_icon="bing-bang-bang-bing-bang-bang-bo",
    layout="wide",
    initial_sidebar_state="expanded",
    menu_items={
        'Get Help':'https://www.extremelycoolapp.com/help',
        'Report a bug':'https://www.extremelycoolapp.com/report-bug',
        'About':'https://www.extremelycoolapp.com/about',

    }

)
st.title("Streamlit show-title")
st.header("Streamlit show-header")
st.subheader("Streamlit show-subheader")

st.write("小猫介绍这是一只名叫“豆包”的小猫，刚满三个月大，个头还没我的手掌长，却已经摆出一副“我才是这个家真正主人”的架势。外貌： 豆包是一只橘白相间的小奶猫，背上披着一层浅浅的橘色虎斑纹，像穿了件条纹小毛衣，下巴到肚皮却是雪白的，仿佛刚在奶油罐里打了个滚。它的耳朵尖尖的，像两片还没发好的小饼干，一双琥珀色的大眼睛圆溜溜的，瞳孔在阳光下缩成一条细线，到了傍晚又变成两颗黑葡萄。粉嫩的小鼻头永远湿漉漉的，打哈欠的时候会露出两颗米粒大的小尖牙。性格： 别看它个头小，胆子却大得离谱。第一次见到扫地机器人时，别的猫早就蹿上柜顶了，它却弓着背、炸着尾巴，围着这个“会动的圆盘”转了三圈，最后伸爪拍了一下，被带着滚了半米远，爬起来若无其事地舔了舔爪子，假装什么都没发生。它还有个“超能力”——无论白天睡得多沉，只要听到塑料袋的窸窣声，三秒内必定出现在你脚边，仰着小脑袋，用夹子般的细嗓门喵喵叫，仿佛在说：“我知道你买了鸡胸肉，别想瞒我。”习性豆包是个“纸箱爱好者”，再贵的猫窝也瞧不上，偏要挤进一个装快递的破纸盒里，把自己折叠成一只橘色牛角包。它睡相极差，四仰八叉露着肚皮是常态，偶尔还会打小呼噜，呼噜声细得像小马达。最搞笑的是它“埋空气”的绝活——哪怕碗里是满满一碗冻干，它吃完也要装模作样地在碗边扒拉两下地板，象征性地“埋”一下，仿佛在说：“今天这顿饭我藏好了，谁也别想偷吃。”小烦恼 目前豆包最大的烦恼有两个：一是怎么把前爪伸进电视屏幕，抓住里面那只飞来飞去的蝴蝶；二是为什么人类的手指那么灵活，而它扒拉了半天也打不开那个装着猫条的抽屉。总之，豆包是一只橘里橘气、元气满满的小猫，它用一团毛茸茸的温暖，把家里的每个角落都填满了呼噜声和笑声。如果你也养了一只，大概会懂——明明是个小捣蛋鬼，却总让你忍不住想把全世界的小鱼干都给它。")
st.image("./resource/9bace9f51a8769c6b97729dd7764009c.jpg",width=300)
st.audio("./resource/news.mp3")
st.video("./resource/news.mp4")
st.logo("./resource/logo.png")
student_data={
    "name":["a","b","c","d","e","f","g","h","i"],
    "age":[1,2,3,4,5,6,7,8,9],
    "sex":["w","m","w","m","w","w","m","w","m"],
    "num":[1,2,3,4,5,6,7,8,9]
}
st.table(student_data)
title=st.text_input("please enter your name")
st.write(f"your name is {title}")

password=st.text_input("please enter your password",type="password")
st.write(f"your password is {password}")

gender=st.radio("please enter your sex",["male","female","unknown"],index=2)
st.write(f"your sex is {gender}")

