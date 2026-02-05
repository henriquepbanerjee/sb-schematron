<?xml version="1.0" encoding="UTF-8"?>
<schema xmlns="http://purl.oclc.org/dsdl/schematron">
  <pattern id="invoice-rules">
    <rule context="invoice">
      <assert test="amount &gt; 0">Invoice amount must be greater than zero.</assert>
    </rule>
  </pattern>
</schema>
