package com.bbs.mp;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.config.rules.DbColumnType;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;

import java.sql.Types;
import java.util.Collections;

public class MybatisPlusCodeGenerator {

    public static void main(String[] args) {
        String url = "jdbc:mysql://127.0.0.1:3306/easybbs?useUnicode=true&characterEncoding=UTF-8" ;
        String username = "root" ;
        String password = "abc941224" ;

        FastAutoGenerator.create(url, username, password)
                .globalConfig(builder -> {
                    builder.author("splifix") // 设置作者
                            //.enableSwagger() // 开启 swagger 模式
                            .outputDir("/Users/hqa/Downloads/CodeGenerator"); // 指定输出目录
                })
                .dataSourceConfig(builder ->
                        builder.typeConvertHandler((globalConfig, typeRegistry, metaInfo) -> {
                            int typeCode = metaInfo.getJdbcType().TYPE_CODE;
                            if (typeCode == Types.SMALLINT) {
                                // 自定义类型转换
                                return DbColumnType.INTEGER;
                            }
                            if(typeCode == Types.TINYINT){
                                return DbColumnType.INTEGER ;
                            }
                            if(typeCode == Types.BIGINT){
                                return DbColumnType.STRING ;
                            }
                            if(typeCode == Types.TIMESTAMP){
                                return DbColumnType.DATE ;
                            }
                            if(typeCode == Types.DATE){
                                return DbColumnType.DATE ;
                            }

                            return typeRegistry.getColumnType(metaInfo);
                        })
                )
                .packageConfig(builder ->
                        builder.parent("com.bbs") // 设置父包名
                                .moduleName("") // 设置父包模块名
                                .pathInfo(Collections.singletonMap(OutputFile.xml, "/Users/hqa/Downloads/CodeGenerator")) // 设置mapperXml生成路径
                )
                .strategyConfig(builder ->
                        builder.addInclude("email_code") // 设置需要生成的表名
//                                .addTablePrefix("t_", "c_") // 设置过滤表前缀
                )
                .templateEngine(new FreemarkerTemplateEngine()) // 使用Freemarker引擎模板，默认的是Velocity引擎模板
                .execute();
    }
}
