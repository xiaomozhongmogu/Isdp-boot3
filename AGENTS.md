4 项目命名规范
4.1 前端
前端文件以模块名分目录管理，如api/pos/sale.js, views/pos/SaleView.vue
前端axios api方法命名：listXxx，getXxx，addXxx，updateXxx，deleteXxx，......
4.2 后端
学习并遵循alibaba Java开发规范，此外命名规范也要遵循所选框架的约定。
domain类去前缀，如表名为pos_category，实体类为Category
mapper接口： CategoryMapper，Mybatis不需要编写实现类。
mapper映射文件：XxxMapper.xml，如mapper/CategoryMapper.xml
mapper方法命名 selectXxxById，selectXxxList，insertXxxx，updateXxx，deleteXxx，count，....
Service接口及实现类: IXxxService, XxxServiceImpl，如ICategoryService，CategoryServiceImpl
Service部分方法命名可以与Mapper保持一致，也可在Service使用更完整命名，提高程序可读性。
Controller类：XxxController，如CategoryController
Controller方法命名：listAll，getByXxx，add，update，deleteById, page, ...
Restful接口路径: 如 /category/listAll,   /category/1
命名建议：controller针对单个功能点，mapper针对单张表，可以使用简洁命名，如get。service尽量使用更加完整的命名，如getProductAndCategoryByProductSn
4.3 数据库
数据库表名含模块名，如pos_sale，sys_user。
表字段名多个单词下划线连接，对应Java命名遵循驼峰原则。如数据库book_name, Java则为bookName。
更多数据库命名规范在项目后期加入数据库时再补充。