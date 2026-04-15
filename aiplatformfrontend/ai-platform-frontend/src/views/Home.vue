<template>
  <div>
    <h2>{{ msg }}</h2>
    <button @click="loadData">测试后端接口</button>
  </div>
</template>

<script>
import axios from "axios";

export default {
  data(){
    return{
      msg: ""
    }
  },
  methods:{
     loadData() {
       axios.get("http://localhost:8080/hello").then(
        res =>{
          this.msg=res.data;
          console.log(res)
        }
       );
     }
  }
};
</script>