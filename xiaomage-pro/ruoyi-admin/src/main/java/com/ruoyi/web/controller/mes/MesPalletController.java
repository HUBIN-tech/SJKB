package com.ruoyi.web.controller.mes;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import javax.servlet.http.HttpServletResponse;


import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.domain.excel.MesPalletUpload;
import com.ruoyi.common.core.domain.mes.MesPallet;
import com.ruoyi.common.core.domain.mes.MesPalletDetail;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.common.utils.file.MimeTypeUtils;
import com.ruoyi.system.service.mes.MesPalletService;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileItemFactory;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.Picture;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFDrawing;
import org.apache.poi.xssf.usermodel.XSSFShape;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.commons.CommonsMultipartFile;
import static java.util.stream.Collectors.toList;

/**
 * 货盘记录Controller
 *
 * @author ruoyi
 * @date 2025-12-31
 */
@RestController
@RequestMapping("/mes/pallet")
public class MesPalletController extends BaseController
{
    @Autowired
    private MesPalletService mesPalletService;

    /**
     * 查询货盘记录列表
     */
    @GetMapping("/list")
    public TableDataInfo list(MesPallet mesPallet)
    {
        startPage();
        List<MesPalletUpload> list = mesPalletService.selectMesPalletList(mesPallet);
        return getDataTable(list);
    }


    /**
     * 查询货盘记录列表
     */
    @GetMapping("/getIndex")
    public TableDataInfo getIndex(MesPallet mesPallet)
    {
        List<MesPallet> list = mesPalletService.getIndex(mesPallet);
        return getDataTable(list);
    }

    /**
     * 获取货盘记录详细信息
     */
    @GetMapping(value = "/getInfoById")
    public AjaxResult getInfoById(String id)
    {
        return success(mesPalletService.selectMesPalletUploadBySkuCode(id));
    }

    /**
     * 获取货盘记录详细信息
     */
    @GetMapping(value = "/getDetail")
    public AjaxResult getDetail(String skuCode,String size)
    {
        return success(mesPalletService.selectMesPalletUploadBySkuCodeSize(skuCode,size));
    }



    /**
     * 导出货盘记录列表
     */
    @Log(title = "货盘记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, MesPallet mesPallet)
    {
        List<MesPalletUpload> list = mesPalletService.selectMesPalletList(mesPallet);
        ExcelUtil<MesPalletUpload> util = new ExcelUtil<MesPalletUpload>(MesPalletUpload.class);
        util.exportExcel(response, list, "货盘记录数据");
    }

    /**
     * 获取货盘记录详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(mesPalletService.selectMesPalletById(id));
    }

    /**
     * 新增货盘记录
     */
    @Log(title = "货盘记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody MesPallet mesPallet)
    {
        return toAjax(mesPalletService.insertMesPallet(mesPallet));
    }

    /**
     * 修改货盘记录
     */
    @Log(title = "货盘记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody MesPallet mesPallet)
    {
        return toAjax(mesPalletService.updateMesPallet(mesPallet));
    }

    /**
     * 删除货盘记录
     */
    @Log(title = "货盘记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(mesPalletService.deleteMesPalletByIds(ids));
    }

    @Log(title = "货盘记录", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<MesPalletUpload> util = new ExcelUtil<MesPalletUpload>(MesPalletUpload.class);
        List<MesPalletUpload> userList = util.importExcel(file.getInputStream());
        for (MesPalletUpload mesPalletUpload : userList) {
            addMesPalletUpload(mesPalletUpload);
        }
//        List<Image> images = getImgList(file);
//        for (int i = 0; i < userList.size(); i++) {
//            MesPalletUpload mesPalletUpload = userList.get(i);
//            Image image = images.get(i+1);
//            String pathname = String.format("%s/%s.jpg", System.getProperty("user.home"), image.fileName);
//            String contentType = "image/jpeg";
//            if (image.bytes == null || image.bytes.length == 0){
//                addMesPalletUpload(mesPalletUpload);
//                continue;
//            }
//            byte[] imageBytes = image.bytes;
//            FileItem item;
//            try {
//                FileItemFactory factory = new DiskFileItemFactory();
//                item = factory.createItem("file", contentType, false, pathname);
//                try (ByteArrayOutputStream bos = new ByteArrayOutputStream(imageBytes.length);
//                     OutputStream os = item.getOutputStream()) {
//                    bos.write(imageBytes);
//                    os.write(bos.toByteArray());
//                }
//                MultipartFile imgFile = new CommonsMultipartFile(item);
//                String avatar = FileUploadUtils.upload(RuoYiConfig.getUploadPath(), imgFile, MimeTypeUtils.IMAGE_EXTENSION, false);
//                mesPalletUpload.setImg(avatar);
//                addMesPalletUpload(mesPalletUpload);
//            } catch (IOException e) {
//
//            }
//        }


        return success("导入完成");
    }

    private List<Image> getImgList(MultipartFile file) throws IOException{
        List<Image> images = new ArrayList<>();
        InputStream in = file.getInputStream();
        XSSFWorkbook workbook = new XSSFWorkbook(in);
        XSSFSheet sheet = workbook.getSheetAt(0);
        XSSFDrawing patriarch = sheet.createDrawingPatriarch();
        List<XSSFShape> shapes = patriarch.getShapes();
        Map<Integer, byte[]> imageByLocations = shapes.stream()
                .filter(Picture.class::isInstance)
                .map(s -> (Picture) s)
                .map(this::toMapEntry)
                .collect(Collectors.toMap(Pair::getKey, Pair::getValue));

        images = StreamSupport.stream(sheet.spliterator(), false)
                .filter(this::isNotHeader)
                .map(row -> new Image(row.getCell(0).toString(), imageByLocations.get(row.getRowNum())))
                .collect(toList());
        return images;
    }

    static class Image {
        String fileName;
        byte[] bytes;

        Image(String fileName, byte[] bytes) {
            this.fileName = fileName;
            this.bytes = bytes;
        }
    }


    boolean isNotHeader(Row row) {
        return !row.getCell(0).toString().toLowerCase().contains("name");
    }

    Pair<Integer, byte[]> toMapEntry(Picture picture) {
        byte[] data = picture.getPictureData().getData();
        ClientAnchor anchor = picture.getClientAnchor();
        return Pair.of(anchor.getRow1(), data);
    }



    private void addMesPalletUpload(MesPalletUpload mesPalletUpload) {
        MesPallet mesPallet = new MesPallet();
        mesPallet.setType(mesPalletUpload.getType());
        mesPallet.setSkuCode(mesPalletUpload.getSkuCode());
        mesPallet.setFactoryName(mesPalletUpload.getFactoryName());
        mesPallet.setEmbryoCost(mesPalletUpload.getEmbryoCost());
        mesPallet.setOnePrintingCost(mesPalletUpload.getOnePrintingCost());
        mesPallet.setTwoPrintingCost(mesPalletUpload.getTwoPrintingCost());
        mesPallet.setImg(mesPalletUpload.getImg());
        mesPallet.setColor(mesPalletUpload.getColor());
        mesPallet.setFabricDatail(mesPalletUpload.getFabricDatail());
        mesPallet.setComponent(mesPalletUpload.getComponent());
        Integer id = mesPalletService.addOrOpdateMesPallet(mesPallet);
        MesPalletDetail mesPalletDetail = new MesPalletDetail();
        mesPalletDetail.setSize(mesPalletUpload.getSize());
        mesPalletDetail.setGramWeight(mesPalletUpload.getGramWeight());
        mesPalletDetail.setInventoryNum(mesPalletUpload.getInventoryNum());
        mesPalletDetail.setMappingEncoding(mesPalletUpload.getMappingEncoding());
        mesPalletDetail.setPalletId(Long.valueOf(id));
        mesPalletService.addOrOpdateMesPalletDetail(mesPalletDetail);

    }
}

