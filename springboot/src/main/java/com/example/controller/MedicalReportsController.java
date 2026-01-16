package com.example.controller;

import cn.hutool.core.io.FileUtil;
import com.example.common.Result;
import com.example.entity.MedicalReports;
import com.example.service.MedicalReportsService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 前端请求接口
 */
@RestController
@RequestMapping("/medicalReports")
public class MedicalReportsController {

    private static final Logger log = LoggerFactory.getLogger(MedicalReportsController.class);

    @Resource
    private MedicalReportsService medicalReportsService;

    @Value("${file.upload.path:./files/medical/}")
    String uploadPath;

    @Value("${file.base-url:http://localhost:8080}")
    String fileBaseUrl;

    /**
     * 新增
     */
    @PostMapping("/add")
    public Result add(@RequestBody MedicalReports medicalReports) {
        medicalReportsService.add(medicalReports);
        return Result.success();
    }

    /**
     * 修改
     */
    @PutMapping("/update")
    public Result update(@RequestBody MedicalReports medicalReports) {
        medicalReportsService.updateById(medicalReports);
        return Result.success();
    }

    /**
     * 单个删除
     */
    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        medicalReportsService.deleteById(id);
        return Result.success();
    }

    /**
     * 批量删除
     */
    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        medicalReportsService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 单个查询
     */
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        MedicalReports medicalReports = medicalReportsService.selectById(id);
        return Result.success(medicalReports);
    }

    /**
     * 查询所有
     */
    @GetMapping("/selectAll")
    public Result selectAll(MedicalReports medicalReports) {
        List<MedicalReports> list = medicalReportsService.selectAll(medicalReports);
        return Result.success(list);
    }

    /**
     * 分页查询
     */
    @GetMapping("/selectPage")
    public Result selectPage(MedicalReports medicalReports,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<MedicalReports> pageInfo = medicalReportsService.selectPage(medicalReports, pageNum, pageSize);
        return Result.success(pageInfo);
    }

    /**
     * 文件上传接口 (新增)
     */
    @PostMapping("/upload")
    public Result upload(@RequestParam("file") MultipartFile file) throws IOException {
        String fileName = file.getOriginalFilename();
        try {
            // 创建存储目录
            if (!FileUtil.isDirectory(uploadPath)) {
                FileUtil.mkdir(uploadPath);
            }

            // 生成唯一文件名
            String uniqueFileName = System.currentTimeMillis() + "-" + fileName;
            String fullFilePath = uploadPath + uniqueFileName;

            // 保存文件
            FileUtil.writeBytes(file.getBytes(), fullFilePath);

            // 构建响应数据
            Map<String, String> result = new HashMap<>();
            result.put("fileName", uniqueFileName);
            result.put("filePath", fileBaseUrl + "/medicalReports/download/" + uniqueFileName);

            return Result.success(result);
        } catch (Exception e) {
            log.error("文件上传失败: " + fileName, e);
            return Result.error("文件上传失败: " + e.getMessage());
        }
    }

    /**
     * 文件下载接口 (新增)
     */
    @GetMapping("/download/{fileName}")
    public void download(@PathVariable String fileName, HttpServletResponse response) {
        try {
            String filePath = uploadPath + fileName;
            if (FileUtil.exist(filePath)) {
                byte[] bytes = FileUtil.readBytes(filePath);

                // 设置响应头
                response.setContentType("application/octet-stream");
                response.setHeader("Content-Disposition", "attachment;filename=" +
                        URLEncoder.encode(fileName, "UTF-8"));

                // 写入响应流
                ServletOutputStream os = response.getOutputStream();
                os.write(bytes);
                os.flush();
                os.close();
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                response.getWriter().write("File not found: " + fileName);
            }
        } catch (Exception e) {
            log.error("文件下载失败: " + fileName, e);
            try {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "文件下载失败");
            } catch (IOException ex) {
                log.error("发送错误响应失败", ex);
            }
        }
    }
}