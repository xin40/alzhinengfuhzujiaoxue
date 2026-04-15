package com.wxh.aiplatformbackend.controller;

import com.wxh.aiplatformbackend.common.Result;
import com.wxh.aiplatformbackend.entity.CodeRecord;
import com.wxh.aiplatformbackend.service.CodeRecordService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CodeRecordController {

    private final CodeRecordService codeRecordService;

    public CodeRecordController(CodeRecordService codeRecordService) {
        this.codeRecordService = codeRecordService;
    }

    @PostMapping("/codeRecord/add")
    public Result<String> add(@RequestBody CodeRecord codeRecord) {
        codeRecordService.save(codeRecord);
        return Result.success("代码记录添加成功", null);
    }

    @GetMapping("/codeRecord/delete")
    public Result<String> delete(@RequestParam long id) {
        codeRecordService.removeById(id);
        return Result.success("代码记录删除成功", null);
    }

    @PostMapping("/codeRecord/update")
    public Result<String> update(@RequestBody CodeRecord codeRecord) {
        codeRecordService.updateById(codeRecord);
        return Result.success("代码记录更新成功", null);
    }

    @GetMapping("/codeRecord/getById")
    public Result<CodeRecord> getById(@RequestParam long id) {
        CodeRecord codeRecord = codeRecordService.getById(id);
        return Result.success("查询成功", codeRecord);
    }

    @GetMapping("/codeRecord/list")
    public Result<List<CodeRecord>> list() {
        List<CodeRecord> codeRecordList = codeRecordService.list();
        return Result.success("查询成功", codeRecordList);
    }
}
