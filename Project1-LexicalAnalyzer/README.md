# Project 1: Rose語言詞法分析器

## 📋 專案概述

這是Rose語言編譯器的第一階段：**詞法分析器 (Lexical Analyzer)**。本專案使用ANTLR4定義詞法規則，將Rose程式碼切分為語言標記(tokens)。

## 🎯 主要功能

- ✅ 識別Rose語言的所有關鍵字和保留字
- ✅ 支援變數識別符 (大寫字母和下底線開頭)
- ✅ 處理整數常數 (正整數)
- ✅ 支援所有運算子和分隔符
- ✅ 忽略空白字元和註解

## 📝 Rose語言詞法規則

### 關鍵字與保留字
```antlr
BEGIN, DECLARE, ELSE, END, EXIT, FOR, IF, IN, 
INTEGER, IS, LOOP, PROCEDURE, READ, THEN, WRITE
```

### 識別符規則
- 首個字元：大寫字母 (A-Z) 或下底線 `_`
- 其餘字元：大寫字母 (A-Z)、下底線 `_`、數字 (0-9)

### 運算子
```
算術: + - * / % 
比較: = <> > >= < <= 
邏輯: && || !
賦值: :=
其他: : .. ; ( )
```

### 常數與分隔符
- 整數：`0` 或 `[1-9][0-9]*`
- 分隔符：分號 `;`、冒號 `:`、括號 `()`

## 🗂️ 檔案結構

```
Project1-LexicalAnalyzer/
├── Rose.g4              # ANTLR4語法定義檔案
├── test.rose            # 測試程式
├── *.java               # 生成的Java類別檔
├── *.class              # 編譯後的類別檔
└── *.interp/*.tokens    # ANTLR4中間檔案
```

## 🛠️ 編譯與執行

### 環境需求
- Java Development Kit (JDK 8+)
- ANTLR4 Command Line Tool

### 操作步驟

1. **安裝ANTLR4**
```bash
# 下載ANTLR4 jar檔案
curl -O https://www.antlr.org/download/antlr-4.9.3-complete.jar
export CLASSPATH=".:antlr-4.9.3-complete.jar:$CLASSPATH"
alias antlr4='java -jar antlr-4.9.3-complete.jar'
```

2. **生成詞法分析器**
```bash
antlr4 -Dlanguage=Java Rose.g4
javac Rose*.java
```

3. **測試詞法分析**
```bash
# 使用grun測試工具 (ANTLR4 TestRig)
java org.antlr.v4.gui.TestRig Rose token -tokens test.rose
```

## 📊 測試範例

### 輸入 (test.rose)
```rose
// A program to sum 1 to N
procedure SUM is
  declare
    N: integer;
    S: integer;
    I: integer;
begin
    read N;
    S := 0;
    S := S + I;
    write S;
end;
```

### 期望輸出 (Token List)
```
[COMMENT (1,0) [@0,0:21='// A program to sum 1 to N',<COMMENT>,1:0]]
[PROCEDURE (4,0) [@22,22:30='procedure',<PROCEDURE>,4:0]]
[ID (4,10) [@23,23:25='SUM',<ID>,4:10]]
[IS (4,14) [@24,26:27='is',<IS>,4:14]]
[DECLARE (6,2) [@25,32:38='declare',<DECLARE>,6:2]]
[ID (8,4) [@26,44:44='N',<ID>,8:4]]
[COLON (8,5) [@27,45:45=':',<COLON>,8:5]]
[INTEGER (8,7) [@28,47:53='integer',<INTEGER>,8:7]]
[SEMI (8,14) [@29,54:54=';',<SEMI>,8:14]]
...
```

## 🔍 技術重點

### ANTLR4語法特點
- 使用正則表達式定義詞法規則
- 支援優先級和結合性設定

### 詞法設計考量
- **詞彙表設計**：合理的關鍵字和運算子選擇
- **衝突解決**：長匹配優先、關鍵字優先於識別符
- **錯誤處理**：識別非法字元並產生錯誤訊息

## 🧪 測試案例

### 基礎測試
1. **關鍵字識別**：所有保留字正確匹配
2. **識別符規則**：`VAR123`, `_TEST`, `HELLO_WORLD`
3. **運算子優先級**：`&&` vs `&`, `<=` vs `<`
4. **常數格式**：`0`, `123`, `999999`

### 邊界測試
1. **非法識別符**：`var` (小寫開頭應報錯)
2. **過長數字**：`999999999` 處理
3. **特殊字元**：註解嵌套、字串邊界
4. **空白處理**：多個空白、制表符、換行

---

**下一步**: 將詞法分析器整合到語法分析器中，實現完整的Parser
