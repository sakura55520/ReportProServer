/*
 * ReportX
 * <p>
 * Copyright 2021
 * <p>
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * <p>
 * http://www.apache.org/licenses/LICENSE-2.0
 * <p>
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package dataunity.data.provider.calcite.dialect;

import dataunity.core.data.provider.StdSqlOperator;
import org.apache.calcite.sql.SqlCall;
import org.apache.calcite.sql.SqlWriter;
import org.apache.calcite.sql.dialect.MysqlSqlDialect;

import java.util.EnumSet;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;

import static dataunity.core.data.provider.StdSqlOperator.ABS;
import static dataunity.core.data.provider.StdSqlOperator.ACOS;
import static dataunity.core.data.provider.StdSqlOperator.AGG_DATE_DAY;
import static dataunity.core.data.provider.StdSqlOperator.AGG_DATE_HOUR;
import static dataunity.core.data.provider.StdSqlOperator.AGG_DATE_MONTH;
import static dataunity.core.data.provider.StdSqlOperator.AGG_DATE_QUARTER;
import static dataunity.core.data.provider.StdSqlOperator.AGG_DATE_WEEK;
import static dataunity.core.data.provider.StdSqlOperator.AGG_DATE_YEAR;
import static dataunity.core.data.provider.StdSqlOperator.ASIN;
import static dataunity.core.data.provider.StdSqlOperator.ATAN;
import static dataunity.core.data.provider.StdSqlOperator.ATAN2;
import static dataunity.core.data.provider.StdSqlOperator.CEILING;
import static dataunity.core.data.provider.StdSqlOperator.COALESCE;
import static dataunity.core.data.provider.StdSqlOperator.CONCAT;
import static dataunity.core.data.provider.StdSqlOperator.COS;
import static dataunity.core.data.provider.StdSqlOperator.COT;
import static dataunity.core.data.provider.StdSqlOperator.DAY;
import static dataunity.core.data.provider.StdSqlOperator.DAY_OF_MONTH;
import static dataunity.core.data.provider.StdSqlOperator.DAY_OF_WEEK;
import static dataunity.core.data.provider.StdSqlOperator.DAY_OF_YEAR;
import static dataunity.core.data.provider.StdSqlOperator.DEGREES;
import static dataunity.core.data.provider.StdSqlOperator.EXP;
import static dataunity.core.data.provider.StdSqlOperator.FLOOR;
import static dataunity.core.data.provider.StdSqlOperator.HOUR;
import static dataunity.core.data.provider.StdSqlOperator.IF;
import static dataunity.core.data.provider.StdSqlOperator.LENGTH;
import static dataunity.core.data.provider.StdSqlOperator.LN;
import static dataunity.core.data.provider.StdSqlOperator.LOG10;
import static dataunity.core.data.provider.StdSqlOperator.LOWER;
import static dataunity.core.data.provider.StdSqlOperator.LTRIM;
import static dataunity.core.data.provider.StdSqlOperator.MINUTE;
import static dataunity.core.data.provider.StdSqlOperator.MOD;
import static dataunity.core.data.provider.StdSqlOperator.MONTH;
import static dataunity.core.data.provider.StdSqlOperator.NOW;
import static dataunity.core.data.provider.StdSqlOperator.POWER;
import static dataunity.core.data.provider.StdSqlOperator.QUARTER;
import static dataunity.core.data.provider.StdSqlOperator.RADIANS;
import static dataunity.core.data.provider.StdSqlOperator.RAND;
import static dataunity.core.data.provider.StdSqlOperator.REPLACE;
import static dataunity.core.data.provider.StdSqlOperator.ROUND;
import static dataunity.core.data.provider.StdSqlOperator.RTRIM;
import static dataunity.core.data.provider.StdSqlOperator.SECOND;
import static dataunity.core.data.provider.StdSqlOperator.SIGN;
import static dataunity.core.data.provider.StdSqlOperator.SIN;
import static dataunity.core.data.provider.StdSqlOperator.SQRT;
import static dataunity.core.data.provider.StdSqlOperator.STDDEV;
import static dataunity.core.data.provider.StdSqlOperator.SUBSTRING;
import static dataunity.core.data.provider.StdSqlOperator.TAN;
import static dataunity.core.data.provider.StdSqlOperator.TRIM;
import static dataunity.core.data.provider.StdSqlOperator.TRUNC;
import static dataunity.core.data.provider.StdSqlOperator.UPPER;
import static dataunity.core.data.provider.StdSqlOperator.WEEK;
import static dataunity.core.data.provider.StdSqlOperator.YEAR;
import static dataunity.core.data.provider.StdSqlOperator.symbolOf;

public class MysqlSqlStdOperatorSupport extends MysqlSqlDialect implements SqlStdOperatorSupport,
    FetchAndOffsetSupport {

    static ConcurrentSkipListSet<StdSqlOperator> OWN_SUPPORTED = new ConcurrentSkipListSet<>(
        EnumSet.of(STDDEV, ABS, CEILING, FLOOR, POWER, ROUND, SQRT, EXP, LOG10, LN, MOD, RAND,
            DEGREES, RADIANS, TRUNC, SIGN,
            ACOS, ASIN, ATAN, ATAN2, SIN, COS, TAN, COT, LENGTH, CONCAT, REPLACE, SUBSTRING, LOWER,
            UPPER, LTRIM, RTRIM, TRIM,
            NOW, DAY, SECOND, MINUTE, HOUR, DAY, WEEK, QUARTER, MONTH, YEAR, DAY_OF_WEEK,
            DAY_OF_MONTH, DAY_OF_YEAR,
            IF, COALESCE, AGG_DATE_YEAR, AGG_DATE_QUARTER, AGG_DATE_MONTH, AGG_DATE_WEEK,
            AGG_DATE_DAY, AGG_DATE_HOUR));

    static {
        OWN_SUPPORTED.addAll(SUPPORTED);
    }

    public MysqlSqlStdOperatorSupport() {
        this(DEFAULT_CONTEXT);
    }

    private MysqlSqlStdOperatorSupport(Context context) {
        super(context);
    }

    @Override
    public void unparseCall(SqlWriter writer, SqlCall call, int leftPrec, int rightPrec) {
        if (isStdSqlOperator(call) && unparseStdSqlOperator(writer, call, leftPrec, rightPrec)) {
            return;
        }
        super.unparseCall(writer, call, leftPrec, rightPrec);
    }

    @Override
    public boolean unparseStdSqlOperator(SqlWriter writer, SqlCall call, int leftPrec,
        int rightPrec) {
        StdSqlOperator operator = symbolOf(call.getOperator().getName());
        switch (operator) {
            case TRUNC:
                renameCallOperator("TRUNCATE", call);
                break;
            case DAY_OF_MONTH:
                renameCallOperator("DAYOFMONTH", call);
                break;
            case AGG_DATE_YEAR:
                writer.print(
                    "YEAR(" + call.getOperandList().get(0).toSqlString(this).getSql() + ")");
                return true;
            case AGG_DATE_QUARTER: {
                String columnName = call.getOperandList().get(0).toSqlString(this).getSql();
                writer.print(
                    "CONCAT(DATE_FORMAT(" + columnName + ",'%Y-'),QUARTER(" + columnName + "))");
                return true;
            }
            case AGG_DATE_MONTH:
                writer.print(
                    "DATE_FORMAT(" + call.getOperandList().get(0).toSqlString(this).getSql()
                        + ",'%Y-%m')");
                return true;
            case AGG_DATE_WEEK:
                writer.print(
                    "DATE_FORMAT(" + call.getOperandList().get(0).toSqlString(this).getSql()
                        + ",'%x-%v')");
                return true;
            case AGG_DATE_DAY:
                writer.print(
                    "DATE_FORMAT(" + call.getOperandList().get(0).toSqlString(this).getSql()
                        + ",'%Y-%m-%d')");
                return true;
            case AGG_DATE_HOUR:
                writer.print(
                    "DATE_FORMAT(" + call.getOperandList().get(0).toSqlString(this).getSql()
                        + ",'%Y-%m-%d %H')");
                return true;
            default:
                break;
        }
        return false;
    }

    @Override
    public void quoteStringLiteral(StringBuilder buf, String charsetName, String val) {
        buf.append(literalQuoteString);
        buf.append(val.replace(literalEndQuoteString, literalEscapedQuote));
        buf.append(literalEndQuoteString);
    }

    @Override
    public Set<StdSqlOperator> supportedOperators() {
        return OWN_SUPPORTED;
    }
}
