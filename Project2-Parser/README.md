# Project 2: Rose語言語法分析器與語法樹

## 📋 專案概述

這是Rose語言編譯器的第二階段：**語法分析器 (Parser) 與抽象語法樹(AST)生成**。本專案建立在Project 1的詞法分析基礎上，實現完整的語法分析功能。

## 🎯 主要功能

- ✅ 完整的Rose語言語法定義
- ✅ 遞歸下降解析器 (Recursive Descent Parser)
- ✅ 抽象語法樹 (AST) 建立和遍歷
- ✅ 語法錯誤檢測與回報
- ✅ Visitor模式實現語法樹操作

## 📝 Rose語言語法規則

### 程式結構
```antlr
program : PROCEDURE IS DECLARE variables BEGIN statements END SEMI ;
```

### 變數宣告
```antlr
variables : variable variables | /* ε */ ;
variable : ID COLON INTEGER SEMI ;
```

### 語句定義
```antlr
statement : assignment_statement
          | if_statement
          | for_statement
          | exit_statement
          | read_statement
          | write_statement ;
```

### 表達式文法
```antlr
// 算術表達式
arith_expression : arith_term arith_expr_chain ;
arith_term : arith_factor arith_term_chain ;
arith_factor : SUB arith_primary | arith_primary ;
arith_term : arith_factor arith_term_chain ;
arith_factor : SUB arith_primary | arith_primary ;
arith_primary : CONST | ID | LPAREN arith_expression RPAREN ;

// 布林表達式  
bool_expression : bool_term bool_expr_chain ;
bool_term : bool_factor bool_term_chain ;
bool_factor : NOT bool_primary | bool_primary ;
bool_primary : arith_expression relation_op arith_expression ;
```

### 算符優先級與結合性
```
優先級 (高→低):
1. NOT (!)
2. MUL (*), DIV (/), MOD (%)
3. ADD (+), SUB (-)
4. 關係運算 (= <> > >= < <=)
5. AND (&&)
6. OR (||)
```

## 🗂️ 檔案結構

```
Project2-Parser/
├── Rose.g4              # ANTLR4語法檔案
├── test.rose            # 測試程式
├── *.java               # 生成的Parser類別
├── *.class              # 編譯後的類別檔
└── *.interp/*.tokens    # ANTLR4中間檔案
```

## 🛠️ 編譯與執行

### 操作步驟

1. **生成語法分析器**
```bash
antlr4 -Dlanguage=Java Rose.g4
javac Rose*.java
```

2. **執行語法分析**
```bash
# 基本語法檢查
java org.antlr.v4.gui.TestRig Rose program test.rose -gui

# 查看語法樹文本
java org.antlr.v4.gui.TestRig Rose program test.rose -tree

# 語法分析模式顯示
java org.antlr.v4.gui.TestRig Rose program test.rose -tokens
```

## 📊 測試範例

### 輸入 (test.rose)
```rose
procedure is
declare
    N: integer;
begin
    read N;
    exit;
end;
```

### 語法樹結構
```
Program
├── Procedure: is
├── Declarations
│   └── Variable: N (integer)
└── Statements
    ├── Read: N
    └── Exit
```

### AST節點類型
```
ProgramContext
├── VariablesContext
│   └── VariableContext (type: integer)
└── StatementsContext
    ├── ReadStatementContext
    └── ExitStatementContext
```

## 🔍 技術重點

### ANTLR4 Parser特性
- **左遞迴消除**: 使用輔助規則避免左遞迴
- **優先級處理**: 算符優先級由語法規則層次實現
- **錯誤恢復**: ANTLR4自動語法錯誤恢復機制
- **Visitor模式**: 自動生成Visitor介面供語法樹遍歷

### 語法設計考量
- **表達式文法**: 左結合性運算的標準實現
- **控制結構**: 嵌套if-else和for迴圈的語法設計
- **變數作用域**: 在declare block中定義變數
- **錯誤處理**: 語法錯誤的準確定位和報告

## 🧪 測試案例

### 語法正確性測試
1. **基本結構**: 空程式、只有聲明的程式
2. **表達式**: 複雜算術和邏輯表達式
3. **控制結構**: 嵌套if-else、for迴圈
4. **邊界情況**: 空語句、最小程式

### 語法錯誤處理
1. **缺少關鍵字**: missing 'begin', 'end', 'declare'
2. **錯誤語句**: 無效的賦值、錯誤的迴圈語法
3. **括號不匹配**: 未配對的左括號或右括號
4. **運算子錯誤**: 無法識別的運算子組合

### 複雜範例
```rose
// 計算階層函數
procedure FACTORIAL is
declare
    N: integer;
    RESULT: integer;
begin
    read N;
    if N <= 1 then
        RESULT := 1;
    else
        RESULT := N * (N - 1); // 這裡只是簡化版
    end if;
    write RESULT;
end;
```

## 🎓 學習收穫

- **語法分析理論**: 上下文無關文法和解析演算法
- **ANTLR4高階應用**: Visitor模式、錯誤處理、語法樹操作
- **程式語言設計**: 運算子優先級、語法糖設計
- **編譯器架構**: Parser與Lexer的分工和整合

## 🔄 與Project 1的整合

此專案建立在Project 1的詞法分析器基礎上：
1. **詞法與語法的分離**: Lexer負責token，Parser負責語法結構
2. **錯誤傳遞**: 詞法錯誤會影響整個語法分析流程  
3. **效能考量**: 語法分析器直接使用詞法分析器的輸出

---

**下一步**: 使用此語法分析器生成的AST來實現程式碼生成器
