# Rose語言範例程式

這個資料夾包含了用於測試編譯器各階段功能的範例程式。

## 📁 檔案說明

### 基礎範例
- `simple_sum.rose` - 基礎輸入輸出和運算
- `conditional.rose` - if-else條件語句

### 現有專案範例
- Project 1測試: `Project1-LexicalAnalyzer/test.rose`
- Project 2測試: `Project2-Parser/test.rose` 
- Project 3測試: `Project3-CodeGenerator/Phase3-X/sample.rose`

## 🚀 使用方式

```bash
# 使用這些範例測試編譯器
cd ../Project1-LexicalAnalyzer
java Main ../samples/simple_sum.rose

cd ../Project2-Parser  
java Main ../samples/conditional.rose

cd ../Project3-CodeGenerator/Phase3-2-CompleteGenerator
java Main ../../../samples/simple_sum.rose
```

## 🎯 測試目標

每個範例都設計來驗證編譯器的特定功能：
- **詞法分析**: 標記識別正確性
- **語法分析**: AST建構完整性  
- **程式碼生成**: MIPS輸出質量

建議按照從簡單到複雜的順序測試範例。
